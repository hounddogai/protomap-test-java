package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCashPositionTemplateRequiredLabelRule(
        String message) implements SeasonalCashPositionTemplateRule {
    @Override
    public List<String> check(SeasonalCashPositionTemplate item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
