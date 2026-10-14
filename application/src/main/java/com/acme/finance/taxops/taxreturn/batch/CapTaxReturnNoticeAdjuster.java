package com.acme.finance.taxops.taxreturn.batch;

public record CapTaxReturnNoticeAdjuster(double cap) implements TaxReturnNoticeStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TaxReturnNotice item, double value) {
        return Math.min(value, cap);
    }
}
