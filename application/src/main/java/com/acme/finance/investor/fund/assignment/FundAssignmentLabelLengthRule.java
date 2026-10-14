package com.acme.finance.investor.fund.assignment;

import java.util.ArrayList;
import java.util.List;

public record FundAssignmentLabelLengthRule(int maxLength) implements FundAssignmentRule {
    @Override
    public List<String> check(FundAssignment item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
