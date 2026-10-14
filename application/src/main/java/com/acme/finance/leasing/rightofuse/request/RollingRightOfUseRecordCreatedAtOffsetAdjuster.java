package com.acme.finance.leasing.rightofuse.request;

public record RollingRightOfUseRecordCreatedAtOffsetAdjuster(double weight) implements RollingRightOfUseRecordStep {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(RollingRightOfUseRecord item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
