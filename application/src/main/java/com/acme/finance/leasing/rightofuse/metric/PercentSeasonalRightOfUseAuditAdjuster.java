package com.acme.finance.leasing.rightofuse.metric;

public record PercentSeasonalRightOfUseAuditAdjuster(double percent) implements SeasonalRightOfUseAuditModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalRightOfUseAudit item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
