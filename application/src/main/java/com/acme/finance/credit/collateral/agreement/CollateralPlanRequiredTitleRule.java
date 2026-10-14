package com.acme.finance.credit.collateral.agreement;

import java.util.ArrayList;
import java.util.List;

public record CollateralPlanRequiredTitleRule(String message) implements CollateralPlanRule {
    @Override
    public List<String> check(CollateralPlan item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
