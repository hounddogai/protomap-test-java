package com.acme.finance.fpna.allocation.slot;

import java.util.ArrayList;
import java.util.List;

public record RegionalAllocationProfileNameLengthRule(int maxLength) implements RegionalAllocationProfileRule {
    @Override
    public List<String> check(RegionalAllocationProfile item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
