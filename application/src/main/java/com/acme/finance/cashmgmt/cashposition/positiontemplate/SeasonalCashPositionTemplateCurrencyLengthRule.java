package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCashPositionTemplateCurrencyLengthRule(
        int maxLength) implements SeasonalCashPositionTemplateRule {
    @Override
    public List<String> check(SeasonalCashPositionTemplate item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
