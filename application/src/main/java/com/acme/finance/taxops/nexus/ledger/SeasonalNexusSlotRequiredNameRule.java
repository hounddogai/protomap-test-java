package com.acme.finance.taxops.nexus.ledger;

import java.util.ArrayList;
import java.util.List;

public record SeasonalNexusSlotRequiredNameRule(String message) implements SeasonalNexusSlotRule {
    @Override
    public List<String> check(SeasonalNexusSlot item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
