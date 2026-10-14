package com.acme.finance.credit.covenant.metric;

import java.util.ArrayList;
import java.util.List;

public record CovenantMetricEntityCodeLengthRule(int maxLength) implements CovenantMetricRule {
    @Override
    public List<String> check(CovenantMetric item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
