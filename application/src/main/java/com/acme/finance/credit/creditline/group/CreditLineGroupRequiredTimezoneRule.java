package com.acme.finance.credit.creditline.group;

import java.util.ArrayList;
import java.util.List;

public record CreditLineGroupRequiredTimezoneRule(String message) implements CreditLineGroupRule {
    @Override
    public List<String> check(CreditLineGroup item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
