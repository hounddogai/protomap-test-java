package com.acme.finance.investor.allocation.proposal;

import java.util.ArrayList;
import java.util.List;

public record AllocationPreferenceRequiredCodeRule(String message) implements AllocationPreferenceRule {
    @Override
    public List<String> check(AllocationPreference item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
