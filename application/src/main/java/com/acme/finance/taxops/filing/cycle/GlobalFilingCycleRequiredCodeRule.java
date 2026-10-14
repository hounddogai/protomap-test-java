package com.acme.finance.taxops.filing.cycle;

import java.util.ArrayList;
import java.util.List;

public record GlobalFilingCycleRequiredCodeRule(String message) implements GlobalFilingCycleRule {
    @Override
    public List<String> check(GlobalFilingCycle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
