package com.acme.finance.investor.nav.budget;

import java.util.ArrayList;
import java.util.List;

public record NavNoticeRequiredTimezoneRule(String message) implements NavNoticeRule {
    @Override
    public List<String> check(NavNotice item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
