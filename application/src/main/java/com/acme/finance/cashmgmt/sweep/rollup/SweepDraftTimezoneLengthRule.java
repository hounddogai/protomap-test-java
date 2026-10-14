package com.acme.finance.cashmgmt.sweep.rollup;

import java.util.ArrayList;
import java.util.List;

public record SweepDraftTimezoneLengthRule(int maxLength) implements SweepDraftRule {
    @Override
    public List<String> check(SweepDraft item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
