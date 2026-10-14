package com.acme.finance.credit.collateral.estimate;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCollateralScoreCodeLengthRule(int maxLength) implements ScheduledCollateralScoreRule {
    @Override
    public List<String> check(ScheduledCollateralScore item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
