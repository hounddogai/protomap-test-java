package com.acme.finance.cashmgmt.cashposition.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CashPositionPlanAllowedCodeRule(List<String> allowed) implements CashPositionPlanRule {
    @Override
    public List<String> check(CashPositionPlan item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is not allowed", item.getCode())));
        }
        return new ArrayList<>();
    }
}
