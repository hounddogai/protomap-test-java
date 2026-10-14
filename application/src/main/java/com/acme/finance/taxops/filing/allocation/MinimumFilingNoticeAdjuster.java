package com.acme.finance.taxops.filing.allocation;

public record MinimumFilingNoticeAdjuster(double minimum) implements FilingNoticeModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FilingNotice item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
