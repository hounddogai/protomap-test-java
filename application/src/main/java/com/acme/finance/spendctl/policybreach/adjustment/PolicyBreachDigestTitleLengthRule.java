package com.acme.finance.spendctl.policybreach.adjustment;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachDigestTitleLengthRule(int maxLength) implements PolicyBreachDigestRule {
    @Override
    public List<String> check(PolicyBreachDigest item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
