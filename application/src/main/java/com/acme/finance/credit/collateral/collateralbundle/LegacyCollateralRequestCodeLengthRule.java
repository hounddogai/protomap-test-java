package com.acme.finance.credit.collateral.collateralbundle;

import java.util.ArrayList;
import java.util.List;

public record LegacyCollateralRequestCodeLengthRule(int maxLength) implements LegacyCollateralRequestRule {
    @Override
    public List<String> check(LegacyCollateralRequest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
