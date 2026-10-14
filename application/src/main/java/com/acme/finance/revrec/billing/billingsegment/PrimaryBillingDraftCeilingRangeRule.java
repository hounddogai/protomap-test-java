package com.acme.finance.revrec.billing.billingsegment;

import java.util.ArrayList;
import java.util.List;

public record PrimaryBillingDraftCeilingRangeRule(double min, double max) implements PrimaryBillingDraftRule {
    @Override
    public List<String> check(PrimaryBillingDraft item) {
        double value = item.getCeiling();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ceiling %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
