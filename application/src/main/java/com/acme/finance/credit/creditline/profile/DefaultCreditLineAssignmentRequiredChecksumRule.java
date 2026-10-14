package com.acme.finance.credit.creditline.profile;

import java.util.ArrayList;
import java.util.List;

public record DefaultCreditLineAssignmentRequiredChecksumRule(
        String message) implements DefaultCreditLineAssignmentRule {
    @Override
    public List<String> check(DefaultCreditLineAssignment item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
