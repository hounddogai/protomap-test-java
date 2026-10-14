package com.acme.finance.cashmgmt.sweep.sweepnotice;

import java.util.ArrayList;
import java.util.List;

public record CappedSweepTemplateRequiredExternalRefRule(String message) implements CappedSweepTemplateRule {
    @Override
    public List<String> check(CappedSweepTemplate item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
