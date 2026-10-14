package com.acme.finance.fpna.allocation.summary;

import java.util.ArrayList;
import java.util.List;

public record SeasonalAllocationPolicyNameLengthRule(int maxLength) implements SeasonalAllocationPolicyRule {
    @Override
    public List<String> check(SeasonalAllocationPolicy item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
