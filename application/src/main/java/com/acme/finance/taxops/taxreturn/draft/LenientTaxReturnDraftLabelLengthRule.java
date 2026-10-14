package com.acme.finance.taxops.taxreturn.draft;

import java.util.ArrayList;
import java.util.List;

public record LenientTaxReturnDraftLabelLengthRule(int maxLength) implements LenientTaxReturnDraftRule {
    @Override
    public List<String> check(LenientTaxReturnDraft item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
