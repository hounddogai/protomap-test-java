package com.acme.finance.credit.collateral.estimate;

import java.util.ArrayList;
import java.util.List;

public record CollateralTargetRequiredTitleRule(String message) implements CollateralTargetRule {
    @Override
    public List<String> check(CollateralTarget item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
