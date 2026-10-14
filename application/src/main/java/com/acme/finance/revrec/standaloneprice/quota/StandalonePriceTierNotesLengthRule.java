package com.acme.finance.revrec.standaloneprice.quota;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceTierNotesLengthRule(int maxLength) implements StandalonePriceTierRule {
    @Override
    public List<String> check(StandalonePriceTier item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
