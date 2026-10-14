package com.acme.finance.regreport.statutoryreturn.proposal;

import java.util.ArrayList;
import java.util.List;

public record StrictStatutoryReturnDraftNameLengthRule(int maxLength) implements StrictStatutoryReturnDraftRule {
    @Override
    public List<String> check(StrictStatutoryReturnDraft item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
