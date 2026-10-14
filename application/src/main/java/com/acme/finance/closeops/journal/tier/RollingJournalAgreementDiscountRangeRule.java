package com.acme.finance.closeops.journal.tier;

import java.util.ArrayList;
import java.util.List;

public record RollingJournalAgreementDiscountRangeRule(double min, double max) implements RollingJournalAgreementRule {
    @Override
    public List<String> check(RollingJournalAgreement item) {
        double value = item.getDiscount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("discount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
