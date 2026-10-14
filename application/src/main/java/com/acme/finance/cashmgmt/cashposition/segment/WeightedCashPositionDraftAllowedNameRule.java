package com.acme.finance.cashmgmt.cashposition.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WeightedCashPositionDraftAllowedNameRule(List<String> allowed) implements WeightedCashPositionDraftRule {
    @Override
    public List<String> check(WeightedCashPositionDraft item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is stale", item.getName())));
        }
        return new ArrayList<>();
    }
}
