package com.acme.finance.fpna.planversion.versionallocation;

public record CapTieredPlanVersionNoticeAdjuster(double cap) implements TieredPlanVersionNoticeModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredPlanVersionNotice item, double value) {
        return Math.min(value, cap);
    }
}
