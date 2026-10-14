package com.acme.finance.investor.allocation.item;

import java.util.ArrayList;
import java.util.List;

public record LegacyAllocationBaselineCodeLengthRule(int maxLength) implements LegacyAllocationBaselineRule {
    @Override
    public List<String> check(LegacyAllocationBaseline item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
