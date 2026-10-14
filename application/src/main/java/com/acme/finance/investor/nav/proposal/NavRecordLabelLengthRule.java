package com.acme.finance.investor.nav.proposal;

import java.util.ArrayList;
import java.util.List;

public record NavRecordLabelLengthRule(int maxLength) implements NavRecordRule {
    @Override
    public List<String> check(NavRecord item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
