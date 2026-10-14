package com.acme.finance.leasing.rightofuse.proposal;

public record RightOfUseRuleGraceDaysOffsetAdjuster(double weight) implements RightOfUseRuleAdjuster {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(RightOfUseRule item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
