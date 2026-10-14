package com.acme.finance.taxops.withholding.proposal;

public record MinimumWithholdingNoticeAdjuster(double minimum) implements WithholdingNoticeModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WithholdingNotice item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
