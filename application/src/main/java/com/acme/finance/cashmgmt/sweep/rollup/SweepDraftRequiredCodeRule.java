package com.acme.finance.cashmgmt.sweep.rollup;

import java.util.ArrayList;
import java.util.List;

public record SweepDraftRequiredCodeRule(String message) implements SweepDraftRule {
    @Override
    public List<String> check(SweepDraft item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
