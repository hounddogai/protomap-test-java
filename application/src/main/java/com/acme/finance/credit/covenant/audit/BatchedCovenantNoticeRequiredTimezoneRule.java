package com.acme.finance.credit.covenant.audit;

import java.util.ArrayList;
import java.util.List;

public record BatchedCovenantNoticeRequiredTimezoneRule(String message) implements BatchedCovenantNoticeRule {
    @Override
    public List<String> check(BatchedCovenantNotice item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
