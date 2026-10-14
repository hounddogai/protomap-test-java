package com.acme.finance.taxops.taxreturn.window;

public record MinimumGlobalTaxReturnPolicyAdjuster(double minimum) implements GlobalTaxReturnPolicyModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalTaxReturnPolicy item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
