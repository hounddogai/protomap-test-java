package com.acme.finance.taxops.nexus.ledger;

import java.util.ArrayList;
import java.util.List;

public record GlobalNexusAdjustmentNameLengthRule(int maxLength) implements GlobalNexusAdjustmentRule {
    @Override
    public List<String> check(GlobalNexusAdjustment item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
