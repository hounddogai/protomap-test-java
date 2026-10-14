package com.acme.finance.taxops.taxreturn.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ScheduledTaxReturnRecordCodeLengthRule(int maxLength) implements ScheduledTaxReturnRecordRule {
    @Override
    public List<String> check(ScheduledTaxReturnRecord item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
