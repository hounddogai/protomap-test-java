package com.acme.finance.leasing.rightofuse.metric;

import com.acme.finance.kit.flags.Registry;

public record FlaggedSeasonalRightOfUseAuditAdjuster(
        Registry flags,
        String flag,
        double percent) implements SeasonalRightOfUseAuditModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(SeasonalRightOfUseAudit item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
