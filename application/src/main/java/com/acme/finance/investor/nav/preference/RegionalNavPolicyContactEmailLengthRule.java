package com.acme.finance.investor.nav.preference;

import java.util.ArrayList;
import java.util.List;

public record RegionalNavPolicyContactEmailLengthRule(int maxLength) implements RegionalNavPolicyRule {
    @Override
    public List<String> check(RegionalNavPolicy item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
