package com.acme.finance.fpna.allocation.allocationslot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PrimaryAllocationSlotCodePrefixRule(String prefix) implements PrimaryAllocationSlotRule {
    @Override
    public List<String> check(PrimaryAllocationSlot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
