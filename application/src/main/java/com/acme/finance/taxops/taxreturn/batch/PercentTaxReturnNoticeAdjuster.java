package com.acme.finance.taxops.taxreturn.batch;

public record PercentTaxReturnNoticeAdjuster(double percent) implements TaxReturnNoticeStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TaxReturnNotice item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
