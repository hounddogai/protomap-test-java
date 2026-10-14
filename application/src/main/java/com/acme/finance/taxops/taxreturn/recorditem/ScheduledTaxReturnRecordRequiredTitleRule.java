package com.acme.finance.taxops.taxreturn.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ScheduledTaxReturnRecordRequiredTitleRule(String message) implements ScheduledTaxReturnRecordRule {
    @Override
    public List<String> check(ScheduledTaxReturnRecord item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
