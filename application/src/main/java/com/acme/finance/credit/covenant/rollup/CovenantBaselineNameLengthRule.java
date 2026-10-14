package com.acme.finance.credit.covenant.rollup;

import java.util.ArrayList;
import java.util.List;

public record CovenantBaselineNameLengthRule(int maxLength) implements CovenantBaselineRule {
    @Override
    public List<String> check(CovenantBaseline item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
