package com.acme.finance.leasing.amortization.notice;

import java.util.ArrayList;
import java.util.List;

public record AmortizationAssignmentCodeLengthRule(int maxLength) implements AmortizationAssignmentRule {
    @Override
    public List<String> check(AmortizationAssignment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
