package com.acme.finance.taxops.filing.recorditem;

import java.util.ArrayList;
import java.util.List;

public record LenientFilingRuleNotesLengthRule(int maxLength) implements LenientFilingRuleRule {
    @Override
    public List<String> check(LenientFilingRule item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
