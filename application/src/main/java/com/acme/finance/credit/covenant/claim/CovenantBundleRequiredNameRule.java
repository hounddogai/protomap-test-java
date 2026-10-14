package com.acme.finance.credit.covenant.claim;

import java.util.ArrayList;
import java.util.List;

public record CovenantBundleRequiredNameRule(String message) implements CovenantBundleRule {
    @Override
    public List<String> check(CovenantBundle item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
