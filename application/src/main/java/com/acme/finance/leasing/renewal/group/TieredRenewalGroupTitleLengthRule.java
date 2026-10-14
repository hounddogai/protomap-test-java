package com.acme.finance.leasing.renewal.group;

import java.util.ArrayList;
import java.util.List;

public record TieredRenewalGroupTitleLengthRule(int maxLength) implements TieredRenewalGroupRule {
    @Override
    public List<String> check(TieredRenewalGroup item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
