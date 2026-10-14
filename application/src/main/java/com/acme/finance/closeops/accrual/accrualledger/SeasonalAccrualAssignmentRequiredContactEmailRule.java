package com.acme.finance.closeops.accrual.accrualledger;

import java.util.ArrayList;
import java.util.List;

public record SeasonalAccrualAssignmentRequiredContactEmailRule(
        String message) implements SeasonalAccrualAssignmentRule {
    @Override
    public List<String> check(SeasonalAccrualAssignment item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
