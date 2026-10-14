package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCashPositionTemplateExternalRefLengthRule(
        int maxLength) implements SeasonalCashPositionTemplateRule {
    @Override
    public List<String> check(SeasonalCashPositionTemplate item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
