package com.acme.finance.credit.creditline.assignment;

public record CapTieredCreditLineAssignmentAdjuster(double cap) implements TieredCreditLineAssignmentFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredCreditLineAssignment item, double value) {
        return Math.min(value, cap);
    }
}
