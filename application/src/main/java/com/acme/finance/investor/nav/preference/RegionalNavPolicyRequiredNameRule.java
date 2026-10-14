package com.acme.finance.investor.nav.preference;

import java.util.ArrayList;
import java.util.List;

public record RegionalNavPolicyRequiredNameRule(String message) implements RegionalNavPolicyRule {
    @Override
    public List<String> check(RegionalNavPolicy item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
