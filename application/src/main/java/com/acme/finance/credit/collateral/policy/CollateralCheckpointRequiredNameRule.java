package com.acme.finance.credit.collateral.policy;

import java.util.ArrayList;
import java.util.List;

public record CollateralCheckpointRequiredNameRule(String message) implements CollateralCheckpointRule {
    @Override
    public List<String> check(CollateralCheckpoint item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
