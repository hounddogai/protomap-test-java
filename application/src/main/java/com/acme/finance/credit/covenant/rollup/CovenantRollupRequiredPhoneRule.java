package com.acme.finance.credit.covenant.rollup;

import java.util.ArrayList;
import java.util.List;

public record CovenantRollupRequiredPhoneRule(String message) implements CovenantRollupRule {
    @Override
    public List<String> check(CovenantRollup item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
