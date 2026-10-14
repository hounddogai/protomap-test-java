package com.acme.finance.revrec.standaloneprice.draft;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceDraftLedgerCodeLengthRule(int maxLength) implements StandalonePriceDraftRule {
    @Override
    public List<String> check(StandalonePriceDraft item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
