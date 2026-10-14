package com.acme.finance.investor.nav.rule;

import java.util.ArrayList;
import java.util.List;

public record StrictNavPolicyRequiredCodeRule(String message) implements StrictNavPolicyRule {
    @Override
    public List<String> check(StrictNavPolicy item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
