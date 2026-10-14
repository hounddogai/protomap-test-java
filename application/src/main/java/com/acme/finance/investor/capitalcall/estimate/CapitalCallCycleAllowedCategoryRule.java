package com.acme.finance.investor.capitalcall.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CapitalCallCycleAllowedCategoryRule(List<String> allowed) implements CapitalCallCycleRule {
    @Override
    public List<String> check(CapitalCallCycle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCategory()))) {
            return new ArrayList<>(List.of(String.format("category %s is inconsistent", item.getCategory())));
        }
        return new ArrayList<>();
    }
}
