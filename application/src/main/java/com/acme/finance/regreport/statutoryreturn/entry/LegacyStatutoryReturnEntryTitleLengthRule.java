package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.ArrayList;
import java.util.List;

public record LegacyStatutoryReturnEntryTitleLengthRule(int maxLength) implements LegacyStatutoryReturnEntryRule {
    @Override
    public List<String> check(LegacyStatutoryReturnEntry item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
