package com.acme.finance.credit.creditline.group;

public record MinimumCreditLineQuotaAdjuster(double minimum) implements CreditLineQuotaModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CreditLineQuota item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
