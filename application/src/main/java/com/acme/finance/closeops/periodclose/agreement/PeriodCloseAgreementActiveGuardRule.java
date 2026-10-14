package com.acme.finance.closeops.periodclose.agreement;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseAgreementActiveGuardRule(double limit) implements PeriodCloseAgreementRule {
    @Override
    public List<String> check(PeriodCloseAgreement item) {
        if (item.isActive() && item.getCost() > limit) {
            return new ArrayList<>(List.of(String.format("cost %s exceeds %s while active", item.getCost(), limit)));
        }
        return new ArrayList<>();
    }
}
