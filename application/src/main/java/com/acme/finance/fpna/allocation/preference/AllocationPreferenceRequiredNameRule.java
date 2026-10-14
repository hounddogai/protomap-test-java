package com.acme.finance.fpna.allocation.preference;

import java.util.ArrayList;
import java.util.List;

public record AllocationPreferenceRequiredNameRule(String message) implements AllocationPreferenceRule {
    @Override
    public List<String> check(AllocationPreference item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
