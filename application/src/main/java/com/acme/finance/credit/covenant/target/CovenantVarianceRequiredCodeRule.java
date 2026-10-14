package com.acme.finance.credit.covenant.target;

import java.util.ArrayList;
import java.util.List;

public record CovenantVarianceRequiredCodeRule(String message) implements CovenantVarianceRule {
    @Override
    public List<String> check(CovenantVariance item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
