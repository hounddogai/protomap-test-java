package com.acme.finance.investor.capitalcall.callcycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LenientCapitalCallThresholdAllowedTitleRule(
        List<String> allowed) implements LenientCapitalCallThresholdRule {
    @Override
    public List<String> check(LenientCapitalCallThreshold item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is not allowed", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
