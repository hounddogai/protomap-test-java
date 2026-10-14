package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCashPositionTemplateLabelLengthRule(int maxLength) implements SeasonalCashPositionTemplateRule {
    @Override
    public List<String> check(SeasonalCashPositionTemplate item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
