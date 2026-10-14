package com.acme.finance.credit.covenant.cycle;

import java.util.ArrayList;
import java.util.List;

public record CovenantCycleRequiredCurrencyRule(String message) implements CovenantCycleRule {
    @Override
    public List<String> check(CovenantCycle item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
