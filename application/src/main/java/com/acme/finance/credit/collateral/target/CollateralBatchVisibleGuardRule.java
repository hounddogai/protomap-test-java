package com.acme.finance.credit.collateral.target;

import java.util.ArrayList;
import java.util.List;

public record CollateralBatchVisibleGuardRule(int limit) implements CollateralBatchRule {
    @Override
    public List<String> check(CollateralBatch item) {
        if (item.isVisible() && item.getRetries() > limit) {
            return new ArrayList<>(List.of(
                    String.format("retries %s exceeds %s while visible", item.getRetries(), limit)));
        }
        return new ArrayList<>();
    }
}
