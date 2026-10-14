package com.acme.finance.investor.allocation.allocationwindow;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record BatchedAllocationAgreementCodePrefixRule(String prefix) implements BatchedAllocationAgreementRule {
    @Override
    public List<String> check(BatchedAllocationAgreement item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
