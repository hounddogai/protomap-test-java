package com.acme.finance.taxops.taxreturn.recorditem;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnDraftRequiredOwnerIdRule(String message) implements TaxReturnDraftRule {
    @Override
    public List<String> check(TaxReturnDraft item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
