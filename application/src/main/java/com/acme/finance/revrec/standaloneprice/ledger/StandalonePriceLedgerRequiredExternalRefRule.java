package com.acme.finance.revrec.standaloneprice.ledger;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceLedgerRequiredExternalRefRule(String message) implements StandalonePriceLedgerRule {
    @Override
    public List<String> check(StandalonePriceLedger item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
