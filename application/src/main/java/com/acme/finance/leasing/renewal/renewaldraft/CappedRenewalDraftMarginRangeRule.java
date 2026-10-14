package com.acme.finance.leasing.renewal.renewaldraft;

import java.util.ArrayList;
import java.util.List;

public record CappedRenewalDraftMarginRangeRule(double min, double max) implements CappedRenewalDraftRule {
    @Override
    public List<String> check(CappedRenewalDraft item) {
        double value = item.getMargin();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("margin %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
