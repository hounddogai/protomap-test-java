package com.acme.finance.cashmgmt.cashposition.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WeightedCashPositionSegmentAllowedCodeRule(
        List<String> allowed) implements WeightedCashPositionSegmentRule {
    @Override
    public List<String> check(WeightedCashPositionSegment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is blocked", item.getCode())));
        }
        return new ArrayList<>();
    }
}
