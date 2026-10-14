package com.acme.finance.revrec.standaloneprice.pricewindow;

import java.util.ArrayList;
import java.util.List;

public record CappedStandalonePriceTemplateLedgerCodeLengthRule(
        int maxLength) implements CappedStandalonePriceTemplateRule {
    @Override
    public List<String> check(CappedStandalonePriceTemplate item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
