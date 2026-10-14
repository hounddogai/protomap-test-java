package com.acme.finance.taxops.taxreturn.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ScheduledTaxReturnRecordRequiredCodeRule(String message) implements ScheduledTaxReturnRecordRule {
    @Override
    public List<String> check(ScheduledTaxReturnRecord item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
