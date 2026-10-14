package com.acme.finance.credit.creditline.recorditem;

public record MinimumCreditLineSummaryAdjuster(double minimum) implements CreditLineSummaryModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CreditLineSummary item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
