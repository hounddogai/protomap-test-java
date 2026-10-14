package com.acme.finance.credit.collateral.forecast;

import java.util.ArrayList;
import java.util.List;

public record CollateralExceptionLocaleLengthRule(int maxLength) implements CollateralExceptionRule {
    @Override
    public List<String> check(CollateralException item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
