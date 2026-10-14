package com.acme.finance.cashmgmt.sweep.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AdaptiveSweepScoreAllowedNameRule(List<String> allowed) implements AdaptiveSweepScoreRule {
    @Override
    public List<String> check(AdaptiveSweepScore item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is out of range", item.getName())));
        }
        return new ArrayList<>();
    }
}
