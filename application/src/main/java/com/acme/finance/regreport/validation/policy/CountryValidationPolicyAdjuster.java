package com.acme.finance.regreport.validation.policy;

import java.util.Map;

public record CountryValidationPolicyAdjuster(Map<String, Double> factors) implements ValidationPolicyModifier {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(ValidationPolicy item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
