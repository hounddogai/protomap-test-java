package com.acme.finance.credit.creditline.milestone;

public record CapCreditLineMilestoneAdjuster(double cap) implements CreditLineMilestoneFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CreditLineMilestone item, double value) {
        return Math.min(value, cap);
    }
}
