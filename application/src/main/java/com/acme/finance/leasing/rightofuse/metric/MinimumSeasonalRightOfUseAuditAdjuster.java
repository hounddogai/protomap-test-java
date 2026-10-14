package com.acme.finance.leasing.rightofuse.metric;

public record MinimumSeasonalRightOfUseAuditAdjuster(double minimum) implements SeasonalRightOfUseAuditModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalRightOfUseAudit item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
