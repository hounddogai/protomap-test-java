package com.acme.finance.credit.collateral.estimate;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCollateralScoreRequiredTitleRule(String message) implements ScheduledCollateralScoreRule {
    @Override
    public List<String> check(ScheduledCollateralScore item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
