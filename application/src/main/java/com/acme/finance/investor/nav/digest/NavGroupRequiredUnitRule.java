package com.acme.finance.investor.nav.digest;

import java.util.ArrayList;
import java.util.List;

public record NavGroupRequiredUnitRule(String message) implements NavGroupRule {
    @Override
    public List<String> check(NavGroup item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
