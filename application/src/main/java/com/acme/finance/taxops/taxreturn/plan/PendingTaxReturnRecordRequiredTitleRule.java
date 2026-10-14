package com.acme.finance.taxops.taxreturn.plan;

import java.util.ArrayList;
import java.util.List;

public record PendingTaxReturnRecordRequiredTitleRule(String message) implements PendingTaxReturnRecordRule {
    @Override
    public List<String> check(PendingTaxReturnRecord item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
