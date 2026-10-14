package com.acme.finance.investor.nav.preference;

import java.util.ArrayList;
import java.util.List;

public record RegionalNavPolicyTimezoneLengthRule(int maxLength) implements RegionalNavPolicyRule {
    @Override
    public List<String> check(RegionalNavPolicy item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
