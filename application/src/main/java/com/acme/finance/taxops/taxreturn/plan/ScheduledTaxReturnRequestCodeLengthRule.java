package com.acme.finance.taxops.taxreturn.plan;

import java.util.ArrayList;
import java.util.List;

public record ScheduledTaxReturnRequestCodeLengthRule(int maxLength) implements ScheduledTaxReturnRequestRule {
    @Override
    public List<String> check(ScheduledTaxReturnRequest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
