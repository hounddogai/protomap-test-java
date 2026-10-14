package com.acme.finance.closeops.elimination.window;

import java.util.ArrayList;
import java.util.List;

public record EliminationSlotRequiredTitleRule(String message) implements EliminationSlotRule {
    @Override
    public List<String> check(EliminationSlot item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
