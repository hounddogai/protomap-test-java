package com.acme.finance.investor.allocation.allocationwindow;

import java.util.ArrayList;
import java.util.List;

public record GlobalAllocationWindowLocaleLengthRule(int maxLength) implements GlobalAllocationWindowRule {
    @Override
    public List<String> check(GlobalAllocationWindow item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
