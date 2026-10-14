package com.acme.finance.taxops.taxlot.bundle;

public record PercentAdaptiveTaxLotDraftAdjuster(double percent) implements AdaptiveTaxLotDraftFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptiveTaxLotDraft item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
