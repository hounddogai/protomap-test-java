package com.acme.finance.taxops.taxreturn.window;

import java.util.Map;

public record NameGlobalTaxReturnPolicyAdjuster(Map<String, Double> factors) implements GlobalTaxReturnPolicyModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(GlobalTaxReturnPolicy item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
