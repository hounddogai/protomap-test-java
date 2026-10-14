package com.acme.finance.leasing.renewal.renewaldraft;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedRenewalDraftAdjuster(double step) implements CappedRenewalDraftFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedRenewalDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}
