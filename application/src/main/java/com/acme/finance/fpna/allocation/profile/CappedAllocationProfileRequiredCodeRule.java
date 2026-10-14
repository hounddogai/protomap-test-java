package com.acme.finance.fpna.allocation.profile;

import java.util.ArrayList;
import java.util.List;

public record CappedAllocationProfileRequiredCodeRule(String message) implements CappedAllocationProfileRule {
    @Override
    public List<String> check(CappedAllocationProfile item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
