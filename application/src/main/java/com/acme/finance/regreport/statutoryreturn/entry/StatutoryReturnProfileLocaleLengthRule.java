package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnProfileLocaleLengthRule(int maxLength) implements StatutoryReturnProfileRule {
    @Override
    public List<String> check(StatutoryReturnProfile item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
