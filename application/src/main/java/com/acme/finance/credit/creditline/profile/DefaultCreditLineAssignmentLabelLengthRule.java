package com.acme.finance.credit.creditline.profile;

import java.util.ArrayList;
import java.util.List;

public record DefaultCreditLineAssignmentLabelLengthRule(int maxLength) implements DefaultCreditLineAssignmentRule {
    @Override
    public List<String> check(DefaultCreditLineAssignment item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
