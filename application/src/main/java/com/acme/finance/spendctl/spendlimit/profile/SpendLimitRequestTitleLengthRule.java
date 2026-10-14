package com.acme.finance.spendctl.spendlimit.profile;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitRequestTitleLengthRule(int maxLength) implements SpendLimitRequestRule {
    @Override
    public List<String> check(SpendLimitRequest item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
