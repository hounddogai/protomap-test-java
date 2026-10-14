package com.acme.finance.taxops.taxreturn.assignment;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnAssignmentFiscalPeriodLengthRule(int maxLength) implements TaxReturnAssignmentRule {
    @Override
    public List<String> check(TaxReturnAssignment item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
