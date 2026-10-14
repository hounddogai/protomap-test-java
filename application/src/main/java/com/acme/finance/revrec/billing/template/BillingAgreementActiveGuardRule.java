package com.acme.finance.revrec.billing.template;

import java.util.ArrayList;
import java.util.List;

public record BillingAgreementActiveGuardRule(double limit) implements BillingAgreementRule {
    @Override
    public List<String> check(BillingAgreement item) {
        if (item.isActive() && item.getAmount() > limit) {
            return new ArrayList<>(List.of(
                    String.format("amount %s exceeds %s while active", item.getAmount(), limit)));
        }
        return new ArrayList<>();
    }
}
