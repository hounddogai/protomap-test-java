package com.acme.finance.credit.collateral.estimate;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCollateralScoreCategoryLengthRule(int maxLength) implements ScheduledCollateralScoreRule {
    @Override
    public List<String> check(ScheduledCollateralScore item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
