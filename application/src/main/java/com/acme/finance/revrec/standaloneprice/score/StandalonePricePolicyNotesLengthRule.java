package com.acme.finance.revrec.standaloneprice.score;

import java.util.ArrayList;
import java.util.List;

public record StandalonePricePolicyNotesLengthRule(int maxLength) implements StandalonePricePolicyRule {
    @Override
    public List<String> check(StandalonePricePolicy item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
