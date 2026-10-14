package com.acme.finance.leasing.remeasurement.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RemeasurementRuleAllowedCountryRule(List<String> allowed) implements RemeasurementRuleRule {
    @Override
    public List<String> check(RemeasurementRule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCountry()))) {
            return new ArrayList<>(List.of(String.format("country %s is stale", item.getCountry())));
        }
        return new ArrayList<>();
    }
}
