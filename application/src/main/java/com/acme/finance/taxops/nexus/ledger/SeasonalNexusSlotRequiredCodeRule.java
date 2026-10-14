package com.acme.finance.taxops.nexus.ledger;

import java.util.ArrayList;
import java.util.List;

public record SeasonalNexusSlotRequiredCodeRule(String message) implements SeasonalNexusSlotRule {
    @Override
    public List<String> check(SeasonalNexusSlot item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
