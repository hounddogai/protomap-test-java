package com.acme.finance.investor.fund.batch;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PendingFundAssignmentCodePrefixRule(String prefix) implements PendingFundAssignmentRule {
    @Override
    public List<String> check(PendingFundAssignment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
