package com.acme.finance.taxops.taxreturn.returngroup;

import java.util.ArrayList;
import java.util.List;

public record CappedTaxReturnSlotRequiredNameRule(String message) implements CappedTaxReturnSlotRule {
    @Override
    public List<String> check(CappedTaxReturnSlot item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
