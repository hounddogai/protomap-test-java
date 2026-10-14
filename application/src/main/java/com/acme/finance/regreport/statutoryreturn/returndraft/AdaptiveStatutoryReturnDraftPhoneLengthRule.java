package com.acme.finance.regreport.statutoryreturn.returndraft;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveStatutoryReturnDraftPhoneLengthRule(int maxLength) implements AdaptiveStatutoryReturnDraftRule {
    @Override
    public List<String> check(AdaptiveStatutoryReturnDraft item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
