package com.acme.finance.leasing.rightofuse.segment;

public record RightOfUseAssignmentSequenceOffsetAdjuster(double weight) implements RightOfUseAssignmentModifier {
    @Override
    public String describe() {
        return String.format("plus sequence times %s", weight);
    }

    @Override
    public double adjust(RightOfUseAssignment item, double value) {
        return value + (double) item.getSequence() * weight;
    }
}
