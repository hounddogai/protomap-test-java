package com.acme.finance.taxops.taxreturn.policy;

import java.util.ArrayList;
import java.util.List;

public record SeasonalTaxReturnTemplateFloorValueRangeRule(
        double min,
        double max) implements SeasonalTaxReturnTemplateRule {
    @Override
    public List<String> check(SeasonalTaxReturnTemplate item) {
        double value = item.getFloorValue();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("floor value %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("floor value %s is above %s", value, max));
        }
        return problems;
    }
}
