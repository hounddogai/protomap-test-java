package com.acme.finance.taxops.taxreturn.window;

import java.util.ArrayList;
import java.util.List;

public record LegacyTaxReturnRecordTitleLengthRule(int maxLength) implements LegacyTaxReturnRecordRule {
    @Override
    public List<String> check(LegacyTaxReturnRecord item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
