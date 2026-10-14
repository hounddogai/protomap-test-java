package com.acme.finance.investor.fund.batch;

import java.util.ArrayList;
import java.util.List;

public record PendingFundAssignmentNotesLengthRule(int maxLength) implements PendingFundAssignmentRule {
    @Override
    public List<String> check(PendingFundAssignment item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
