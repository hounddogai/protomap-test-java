package com.acme.finance.taxops.taxreturn.draft;

import java.util.ArrayList;
import java.util.List;

public record LenientTaxReturnDraftTaxRateRangeRule(double min, double max) implements LenientTaxReturnDraftRule {
    @Override
    public List<String> check(LenientTaxReturnDraft item) {
        double value = item.getTaxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tax rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
