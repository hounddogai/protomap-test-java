package com.acme.finance.investor.capitalcall.template;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCapitalCallTemplateGlAccountLengthRule(int maxLength) implements SeasonalCapitalCallTemplateRule {
    @Override
    public List<String> check(SeasonalCapitalCallTemplate item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
