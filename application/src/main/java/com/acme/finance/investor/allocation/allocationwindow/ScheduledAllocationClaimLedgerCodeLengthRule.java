package com.acme.finance.investor.allocation.allocationwindow;

import java.util.ArrayList;
import java.util.List;

public record ScheduledAllocationClaimLedgerCodeLengthRule(int maxLength) implements ScheduledAllocationClaimRule {
    @Override
    public List<String> check(ScheduledAllocationClaim item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
