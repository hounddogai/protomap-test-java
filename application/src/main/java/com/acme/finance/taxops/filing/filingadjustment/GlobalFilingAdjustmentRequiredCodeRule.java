package com.acme.finance.taxops.filing.filingadjustment;

import java.util.ArrayList;
import java.util.List;

public record GlobalFilingAdjustmentRequiredCodeRule(String message) implements GlobalFilingAdjustmentRule {
    @Override
    public List<String> check(GlobalFilingAdjustment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
