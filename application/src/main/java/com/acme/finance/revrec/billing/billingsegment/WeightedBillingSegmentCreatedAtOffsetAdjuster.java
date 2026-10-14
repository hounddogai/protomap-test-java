package com.acme.finance.revrec.billing.billingsegment;

public record WeightedBillingSegmentCreatedAtOffsetAdjuster(double weight) implements WeightedBillingSegmentStep {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(WeightedBillingSegment item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
