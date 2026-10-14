package com.acme.finance.investor.allocation.item;

import java.util.ArrayList;
import java.util.List;

public record ManualAllocationLedgerRegionLengthRule(int maxLength) implements ManualAllocationLedgerRule {
    @Override
    public List<String> check(ManualAllocationLedger item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
