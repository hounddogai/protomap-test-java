package com.acme.finance.revrec.standaloneprice.ledger;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceLedgerNameLengthRule(int maxLength) implements StandalonePriceLedgerRule {
    @Override
    public List<String> check(StandalonePriceLedger item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
