package com.acme.finance.taxops.taxlot.entry;

import java.util.ArrayList;
import java.util.List;

public record TaxLotEntryRequiredExternalRefRule(String message) implements TaxLotEntryRule {
    @Override
    public List<String> check(TaxLotEntry item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
