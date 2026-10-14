package com.acme.finance.cashmgmt.sweep.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SweepTargetAllowedCategoryRule(List<String> allowed) implements SweepTargetRule {
    @Override
    public List<String> check(SweepTarget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCategory()))) {
            return new ArrayList<>(List.of(String.format("category %s is unknown", item.getCategory())));
        }
        return new ArrayList<>();
    }
}
