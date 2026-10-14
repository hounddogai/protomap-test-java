package com.acme.finance.investor.allocation.allocationwindow;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalAllocationWindowAllowedLocaleRule(List<String> allowed) implements GlobalAllocationWindowRule {
    @Override
    public List<String> check(GlobalAllocationWindow item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLocale()))) {
            return new ArrayList<>(List.of(String.format("locale %s is stale", item.getLocale())));
        }
        return new ArrayList<>();
    }
}
