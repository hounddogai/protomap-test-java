package com.acme.finance.cashmgmt.sweep.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SweepCycleAllowedTitleRule(List<String> allowed) implements SweepCycleRule {
    @Override
    public List<String> check(SweepCycle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is missing", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
