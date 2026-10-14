package com.acme.finance.fpna.allocation.policy;

public record StrictAllocationNoticeAmountOffsetAdjuster(double weight) implements StrictAllocationNoticeModifier {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(StrictAllocationNotice item, double value) {
        return value + item.getAmount() * weight;
    }
}
