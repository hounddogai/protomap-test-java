package com.acme.finance.fpna.allocation.bundle;

import java.util.ArrayList;
import java.util.List;

public record BatchedAllocationEntryCodeLengthRule(int maxLength) implements BatchedAllocationEntryRule {
    @Override
    public List<String> check(BatchedAllocationEntry item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
