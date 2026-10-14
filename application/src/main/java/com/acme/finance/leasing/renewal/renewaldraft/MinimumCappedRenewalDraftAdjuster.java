package com.acme.finance.leasing.renewal.renewaldraft;

public record MinimumCappedRenewalDraftAdjuster(double minimum) implements CappedRenewalDraftFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CappedRenewalDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
