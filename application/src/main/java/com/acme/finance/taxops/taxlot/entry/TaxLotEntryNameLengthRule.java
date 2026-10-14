package com.acme.finance.taxops.taxlot.entry;

import java.util.ArrayList;
import java.util.List;

public record TaxLotEntryNameLengthRule(int maxLength) implements TaxLotEntryRule {
    @Override
    public List<String> check(TaxLotEntry item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
