package com.acme.finance.fpna.allocation.request;

import java.util.ArrayList;
import java.util.List;

public record PrimaryAllocationProfileRequiredCodeRule(String message) implements PrimaryAllocationProfileRule {
    @Override
    public List<String> check(PrimaryAllocationProfile item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
