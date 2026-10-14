package com.acme.finance.spendctl.spendlimit.notice;

public record PercentSpendLimitNoticeAdjuster(double percent) implements SpendLimitNoticeModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SpendLimitNotice item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
