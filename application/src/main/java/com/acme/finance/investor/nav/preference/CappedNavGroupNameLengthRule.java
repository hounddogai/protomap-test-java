package com.acme.finance.investor.nav.preference;

import java.util.ArrayList;
import java.util.List;

public record CappedNavGroupNameLengthRule(int maxLength) implements CappedNavGroupRule {
    @Override
    public List<String> check(CappedNavGroup item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
