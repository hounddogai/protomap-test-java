package com.acme.finance.fpna.allocation.manifest;

import java.util.ArrayList;
import java.util.List;

public record PrimaryAllocationExceptionRequiredEntityCodeRule(
        String message) implements PrimaryAllocationExceptionRule {
    @Override
    public List<String> check(PrimaryAllocationException item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
