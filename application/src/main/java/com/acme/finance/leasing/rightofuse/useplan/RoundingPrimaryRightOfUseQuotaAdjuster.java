package com.acme.finance.leasing.rightofuse.useplan;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimaryRightOfUseQuotaAdjuster(double step) implements PrimaryRightOfUseQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimaryRightOfUseQuota item, double value) {
        return Numbers.roundTo(value, step);
    }
}
