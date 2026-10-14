package com.acme.finance.credit.collateral.digest;

public record CollateralNoticeAmountOffsetAdjuster(double weight) implements CollateralNoticeFactor {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(CollateralNotice item, double value) {
        return value + item.getAmount() * weight;
    }
}
