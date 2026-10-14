package com.acme.finance.credit.covenant.rollup;

import java.util.ArrayList;
import java.util.List;

public record CovenantBaselineRequiredNameRule(String message) implements CovenantBaselineRule {
    @Override
    public List<String> check(CovenantBaseline item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
