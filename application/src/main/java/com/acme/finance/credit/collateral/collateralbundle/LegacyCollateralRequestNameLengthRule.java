package com.acme.finance.credit.collateral.collateralbundle;

import java.util.ArrayList;
import java.util.List;

public record LegacyCollateralRequestNameLengthRule(int maxLength) implements LegacyCollateralRequestRule {
    @Override
    public List<String> check(LegacyCollateralRequest item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
