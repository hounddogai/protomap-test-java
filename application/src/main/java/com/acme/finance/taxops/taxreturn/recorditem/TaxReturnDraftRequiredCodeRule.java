package com.acme.finance.taxops.taxreturn.recorditem;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnDraftRequiredCodeRule(String message) implements TaxReturnDraftRule {
    @Override
    public List<String> check(TaxReturnDraft item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
