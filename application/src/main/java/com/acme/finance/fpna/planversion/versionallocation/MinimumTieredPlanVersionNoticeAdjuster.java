package com.acme.finance.fpna.planversion.versionallocation;

public record MinimumTieredPlanVersionNoticeAdjuster(double minimum) implements TieredPlanVersionNoticeModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TieredPlanVersionNotice item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
