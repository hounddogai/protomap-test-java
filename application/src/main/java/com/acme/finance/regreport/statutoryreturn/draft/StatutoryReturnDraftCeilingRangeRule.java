package com.acme.finance.regreport.statutoryreturn.draft;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnDraftCeilingRangeRule(double min, double max) implements StatutoryReturnDraftRule {
    @Override
    public List<String> check(StatutoryReturnDraft item) {
        double value = item.getCeiling();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ceiling %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
