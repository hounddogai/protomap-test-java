package com.acme.finance.fpna.allocation.allocationslot;

import java.util.ArrayList;
import java.util.List;

public record FallbackAllocationOverrideOwnerIdLengthRule(int maxLength) implements FallbackAllocationOverrideRule {
    @Override
    public List<String> check(FallbackAllocationOverride item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
