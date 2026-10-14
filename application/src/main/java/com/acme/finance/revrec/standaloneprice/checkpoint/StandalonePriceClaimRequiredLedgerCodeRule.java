package com.acme.finance.revrec.standaloneprice.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceClaimRequiredLedgerCodeRule(String message) implements StandalonePriceClaimRule {
    @Override
    public List<String> check(StandalonePriceClaim item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
