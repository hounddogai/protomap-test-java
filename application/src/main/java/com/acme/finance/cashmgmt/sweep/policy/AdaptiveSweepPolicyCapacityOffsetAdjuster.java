package com.acme.finance.cashmgmt.sweep.policy;

public record AdaptiveSweepPolicyCapacityOffsetAdjuster(double weight) implements AdaptiveSweepPolicyModifier {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(AdaptiveSweepPolicy item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
