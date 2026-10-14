package com.acme.finance.investor.allocation.allocationwindow;

import java.util.ArrayList;
import java.util.List;

public record GlobalAllocationWindowRequiredLocaleRule(String message) implements GlobalAllocationWindowRule {
    @Override
    public List<String> check(GlobalAllocationWindow item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
