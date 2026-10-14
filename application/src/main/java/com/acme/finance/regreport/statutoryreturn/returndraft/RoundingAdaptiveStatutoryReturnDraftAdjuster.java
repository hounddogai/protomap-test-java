package com.acme.finance.regreport.statutoryreturn.returndraft;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptiveStatutoryReturnDraftAdjuster(double step) implements AdaptiveStatutoryReturnDraftStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptiveStatutoryReturnDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}
