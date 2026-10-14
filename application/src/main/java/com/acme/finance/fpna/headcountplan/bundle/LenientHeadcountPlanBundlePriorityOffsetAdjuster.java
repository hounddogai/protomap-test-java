package com.acme.finance.fpna.headcountplan.bundle;

public record LenientHeadcountPlanBundlePriorityOffsetAdjuster(
        double weight) implements LenientHeadcountPlanBundleModifier {
    @Override
    public String describe() {
        return String.format("plus priority times %s", weight);
    }

    @Override
    public double adjust(LenientHeadcountPlanBundle item, double value) {
        return value + (double) item.getPriority() * weight;
    }
}
