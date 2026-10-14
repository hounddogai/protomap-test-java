package com.acme.finance.regreport.statutoryreturn.draft;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnDraftLabelLengthRule(int maxLength) implements StatutoryReturnDraftRule {
    @Override
    public List<String> check(StatutoryReturnDraft item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
