package com.acme.finance.credit.collateral.digest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCollateralNoticeAdjuster(double step) implements CollateralNoticeFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CollateralNotice item, double value) {
        return Numbers.roundTo(value, step);
    }
}
