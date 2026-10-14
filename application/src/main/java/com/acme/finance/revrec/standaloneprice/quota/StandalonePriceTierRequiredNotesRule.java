package com.acme.finance.revrec.standaloneprice.quota;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceTierRequiredNotesRule(String message) implements StandalonePriceTierRule {
    @Override
    public List<String> check(StandalonePriceTier item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
