package com.acme.finance.investor.allocation.allocationwindow;

import java.util.ArrayList;
import java.util.List;

public record GlobalAllocationWindowRequiredCodeRule(String message) implements GlobalAllocationWindowRule {
    @Override
    public List<String> check(GlobalAllocationWindow item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
