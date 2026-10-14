package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.ArrayList;
import java.util.List;

public record LegacyStatutoryReturnEntryCodeLengthRule(int maxLength) implements LegacyStatutoryReturnEntryRule {
    @Override
    public List<String> check(LegacyStatutoryReturnEntry item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
