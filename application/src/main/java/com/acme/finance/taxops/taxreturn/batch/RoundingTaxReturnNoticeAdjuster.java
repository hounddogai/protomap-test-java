package com.acme.finance.taxops.taxreturn.batch;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTaxReturnNoticeAdjuster(double step) implements TaxReturnNoticeStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TaxReturnNotice item, double value) {
        return Numbers.roundTo(value, step);
    }
}
