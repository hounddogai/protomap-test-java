package com.acme.finance.taxops.taxlot.exception;

import java.util.ArrayList;
import java.util.List;

public record TaxLotDraftSourceLengthRule(int maxLength) implements TaxLotDraftRule {
    @Override
    public List<String> check(TaxLotDraft item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
