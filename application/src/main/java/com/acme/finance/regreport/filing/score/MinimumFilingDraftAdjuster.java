package com.acme.finance.regreport.filing.score;

public record MinimumFilingDraftAdjuster(double minimum) implements FilingDraftAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FilingDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
