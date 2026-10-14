package com.acme.finance.investor.nav.preference;

import java.util.ArrayList;
import java.util.List;

public record CappedNavGroupRequiredNameRule(String message) implements CappedNavGroupRule {
    @Override
    public List<String> check(CappedNavGroup item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
