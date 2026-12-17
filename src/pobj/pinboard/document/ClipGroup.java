package pobj.pinboard.document;

import java.util.ArrayList;
import java.util.List;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class ClipGroup extends AbstractClip implements Composite{
	
	private List<Clip> clips;
	
	public ClipGroup() {
		super(Double.MAX_VALUE, Double.MAX_VALUE, Double.MIN_VALUE, Double.MIN_VALUE, Color.TRANSPARENT);
		this.clips = new ArrayList<Clip>();
	}
	
	@Override
	public void move(double x, double y) {
		super.move(x, y);
		for(Clip c : clips) {
			c.move(x, y);
		}
	}

	@Override
	public void draw(GraphicsContext ctx) {
		for(Clip c : this.clips) {
			c.draw(ctx);
		}
	}

	@Override
	public Clip copy() {
		ClipGroup groupCopy = new ClipGroup();
		for(Clip c : this.clips) {
			groupCopy.addClip(c.copy());
		}
		return groupCopy;
	}

	@Override
	public List<Clip> getClips() {
		return this.clips;
	}

	@Override
	public void addClip(Clip toAdd) {
		this.clips.add(toAdd);
		super.setGeometry(Math.min(toAdd.getLeft(), super.getLeft()), Math.min(toAdd.getTop(), super.getTop()), 
						Math.max(toAdd.getRight(), super.getRight()), Math.max(toAdd.getBottom(), super.getBottom())
				);
	}

	@Override
	public void removeClip(Clip toRemove) {
		if(this.clips.contains(toRemove)) {
			this.clips.remove(toRemove);
			if(this.clips.isEmpty()) return;
			
			double left=Double.MAX_VALUE, top=Double.MAX_VALUE, right=Double.MIN_VALUE, bottom = Double.MIN_VALUE;
			for(Clip c : this.clips) {
				left = Math.min(left, c.getLeft());
				top = Math.min(top, c.getTop());
				
				right = Math.max(right, c.getRight());
				bottom = Math.max(bottom, c.getBottom());
			}
			super.setGeometry(left, top, right, bottom);
		}
	}
	

	
}
