package com.acme.finance.taxops.nexus.ledger;

import java.util.ArrayList;
import java.util.List;

public record SeasonalNexusSlotCostCenterLengthRule(int maxLength) implements SeasonalNexusSlotRule {
    @Override
    public List<String> check(SeasonalNexusSlot item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
