package com.acme.finance.leasing.lease.rule;

import java.util.ArrayList;
import java.util.List;

public record DefaultLeaseRuleNotesLengthRule(int maxLength) implements DefaultLeaseRuleRule {
    @Override
    public List<String> check(DefaultLeaseRule item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
