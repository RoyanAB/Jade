package snownee.jade.api.ui;

import net.minecraft.text.Text;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;

public abstract class ProgressStyle {

	@Nullable
	protected IElement overlay;
	protected boolean fitContentX = true;
	protected boolean fitContentY = true;
	protected Direction2D direction = Direction2D.RIGHT;

	@Contract("_ -> this")
	public ProgressStyle color(int color) {
		return color(color, color);
	}

	@Contract("_, _ -> this")
	public abstract ProgressStyle color(int color, int color2);

	@Contract("_ -> this")
	public abstract ProgressStyle textColor(int color);

	@Contract("_ -> this")
	public ProgressStyle direction(Direction2D direction) {
		this.direction = Objects.requireNonNull(direction);
		return this;
	}

	public Direction2D direction() {
		return direction;
	}

	@Contract("_ -> this")
	public ProgressStyle overlay(IElement overlay) {
		this.overlay = overlay;
		return this;
	}

	@Contract("_ -> this")
	public ProgressStyle fitContentX(boolean fitContentX) {
		this.fitContentX = fitContentX;
		return this;
	}

	public boolean fitContentX() {
		return fitContentX;
	}

	@Contract("_ -> this")
	public ProgressStyle fitContentY(boolean fitContentY) {
		this.fitContentY = fitContentY;
		return this;
	}

	public boolean fitContentY() {
		return fitContentY;
	}

	public abstract void render(float x, float y, float w, float h, float progress, Text text);
}
