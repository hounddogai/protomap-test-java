package com.acme.finance.cashmgmt.pool.entry;

import com.acme.finance.kit.flags.Registry;

public record FlaggedTieredPoolNoticeAdjuster(
        Registry flags,
        String flag,
        double percent) implements TieredPoolNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(TieredPoolNotice item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
