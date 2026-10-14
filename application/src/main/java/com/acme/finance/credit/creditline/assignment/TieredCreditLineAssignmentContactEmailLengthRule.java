package com.acme.finance.credit.creditline.assignment;

import java.util.ArrayList;
import java.util.List;

public record TieredCreditLineAssignmentContactEmailLengthRule(
        int maxLength) implements TieredCreditLineAssignmentRule {
    @Override
    public List<String> check(TieredCreditLineAssignment item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
