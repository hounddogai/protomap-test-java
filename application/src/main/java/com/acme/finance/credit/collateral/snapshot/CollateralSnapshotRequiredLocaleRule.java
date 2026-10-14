package com.acme.finance.credit.collateral.snapshot;

import java.util.ArrayList;
import java.util.List;

public record CollateralSnapshotRequiredLocaleRule(String message) implements CollateralSnapshotRule {
    @Override
    public List<String> check(CollateralSnapshot item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
