package com.acme.finance.closeops.reconciliation.agreement;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationTemplateApprovedGuardRule(double limit) implements ReconciliationTemplateRule {
    @Override
    public List<String> check(ReconciliationTemplate item) {
        if (item.isApproved() && item.getInterestRate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("interest rate %s exceeds %s while approved", item.getInterestRate(), limit)));
        }
        return new ArrayList<>();
    }
}
