package com.acme.finance.cashmgmt.cashposition.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CashPositionTemplateAllowedTitleRule(List<String> allowed) implements CashPositionTemplateRule {
    @Override
    public List<String> check(CashPositionTemplate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is stale", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
