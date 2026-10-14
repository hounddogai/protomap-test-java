package com.acme.finance.closeops.accrual.summary;

import java.util.ArrayList;
import java.util.List;

public record StrictAccrualSummaryArchivedGuardRule(double limit) implements StrictAccrualSummaryRule {
    @Override
    public List<String> check(StrictAccrualSummary item) {
        if (item.isArchived() && item.getInterestRate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("interest rate %s exceeds %s while archived", item.getInterestRate(), limit)));
        }
        return new ArrayList<>();
    }
}
