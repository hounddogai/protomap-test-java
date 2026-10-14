package com.acme.finance.investor.nav.draft;

import java.util.ArrayList;
import java.util.List;

public record ScheduledNavQuotaCodeLengthRule(int maxLength) implements ScheduledNavQuotaRule {
    @Override
    public List<String> check(ScheduledNavQuota item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
