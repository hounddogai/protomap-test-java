package com.acme.finance.regreport.statutoryreturn.returndraft;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveStatutoryReturnDraftLabelLengthRule(int maxLength) implements AdaptiveStatutoryReturnDraftRule {
    @Override
    public List<String> check(AdaptiveStatutoryReturnDraft item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
