package com.acme.finance.cashmgmt.cashposition.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CashPositionBaselineAllowedNameRule(List<String> allowed) implements CashPositionBaselineRule {
    @Override
    public List<String> check(CashPositionBaseline item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is above maximum", item.getName())));
        }
        return new ArrayList<>();
    }
}
