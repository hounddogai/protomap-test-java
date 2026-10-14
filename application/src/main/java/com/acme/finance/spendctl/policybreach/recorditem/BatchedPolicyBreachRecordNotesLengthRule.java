package com.acme.finance.spendctl.policybreach.recorditem;

import java.util.ArrayList;
import java.util.List;

public record BatchedPolicyBreachRecordNotesLengthRule(int maxLength) implements BatchedPolicyBreachRecordRule {
    @Override
    public List<String> check(BatchedPolicyBreachRecord item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
