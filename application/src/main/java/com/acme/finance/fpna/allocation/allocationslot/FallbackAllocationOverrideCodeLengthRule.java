package com.acme.finance.fpna.allocation.allocationslot;

import java.util.ArrayList;
import java.util.List;

public record FallbackAllocationOverrideCodeLengthRule(int maxLength) implements FallbackAllocationOverrideRule {
    @Override
    public List<String> check(FallbackAllocationOverride item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
