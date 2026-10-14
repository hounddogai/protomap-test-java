package com.acme.finance.cashmgmt.sweep.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SeasonalSweepGroupAllowedCodeRule(List<String> allowed) implements SeasonalSweepGroupRule {
    @Override
    public List<String> check(SeasonalSweepGroup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is inconsistent", item.getCode())));
        }
        return new ArrayList<>();
    }
}
