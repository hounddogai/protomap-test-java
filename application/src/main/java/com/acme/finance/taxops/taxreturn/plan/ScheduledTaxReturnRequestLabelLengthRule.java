package com.acme.finance.taxops.taxreturn.plan;

import java.util.ArrayList;
import java.util.List;

public record ScheduledTaxReturnRequestLabelLengthRule(int maxLength) implements ScheduledTaxReturnRequestRule {
    @Override
    public List<String> check(ScheduledTaxReturnRequest item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
