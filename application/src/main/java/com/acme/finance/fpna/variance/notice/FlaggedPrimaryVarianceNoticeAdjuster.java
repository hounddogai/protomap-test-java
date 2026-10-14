package com.acme.finance.fpna.variance.notice;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPrimaryVarianceNoticeAdjuster(
        Registry flags,
        String flag,
        double percent) implements PrimaryVarianceNoticeFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PrimaryVarianceNotice item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
