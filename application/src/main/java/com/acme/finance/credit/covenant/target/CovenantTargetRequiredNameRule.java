package com.acme.finance.credit.covenant.target;

import java.util.ArrayList;
import java.util.List;

public record CovenantTargetRequiredNameRule(String message) implements CovenantTargetRule {
    @Override
    public List<String> check(CovenantTarget item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
