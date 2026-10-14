package com.acme.finance.taxops.withholding.milestone;

import java.util.ArrayList;
import java.util.List;

public record RegionalWithholdingRuleNotesLengthRule(int maxLength) implements RegionalWithholdingRuleRule {
    @Override
    public List<String> check(RegionalWithholdingRule item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
