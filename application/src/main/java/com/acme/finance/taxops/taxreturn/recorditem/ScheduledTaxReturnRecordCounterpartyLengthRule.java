package com.acme.finance.taxops.taxreturn.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ScheduledTaxReturnRecordCounterpartyLengthRule(int maxLength) implements ScheduledTaxReturnRecordRule {
    @Override
    public List<String> check(ScheduledTaxReturnRecord item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
