package com.acme.finance.fpna.allocation.summary;

import java.util.ArrayList;
import java.util.List;

public record SeasonalAllocationPolicyRequiredCodeRule(String message) implements SeasonalAllocationPolicyRule {
    @Override
    public List<String> check(SeasonalAllocationPolicy item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
