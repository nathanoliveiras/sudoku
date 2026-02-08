package br.com.dio.model;

public class Space {
    private final int expected;

    private final boolean fixed;

    private Integer actual;

    public Space(final int expected, final boolean fixed) {
	this.expected = expected;
	this.fixed = fixed;
	if (fixed) {
	    actual = expected;
	}
    }

    public Integer getActual() {
	return actual;
    }

    public int getExpected() {
	return expected;
    }

    public boolean isFixed() {
	return fixed;
    }

    public void setActual(final Integer pActual) {
	if (fixed) {
	    return;
	}
	actual = pActual;
    }
    public void clearSpace(){
	setActual(null);
    }
}
