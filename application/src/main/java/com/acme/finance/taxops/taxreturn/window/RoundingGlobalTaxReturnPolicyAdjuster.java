package com.acme.finance.taxops.taxreturn.window;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalTaxReturnPolicyAdjuster(double step) implements GlobalTaxReturnPolicyModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalTaxReturnPolicy item, double value) {
        return Numbers.roundTo(value, step);
    }
}
