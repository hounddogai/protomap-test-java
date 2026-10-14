package com.acme.finance.taxops.filing.filingadjustment;

import java.util.ArrayList;
import java.util.List;

public record GlobalFilingAdjustmentRequiredTitleRule(String message) implements GlobalFilingAdjustmentRule {
    @Override
    public List<String> check(GlobalFilingAdjustment item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
