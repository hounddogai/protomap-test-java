package com.acme.finance.leasing.rightofuse.request;

public record PendingRightOfUseRequestEndsAtOffsetAdjuster(double weight) implements PendingRightOfUseRequestFactor {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(PendingRightOfUseRequest item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
