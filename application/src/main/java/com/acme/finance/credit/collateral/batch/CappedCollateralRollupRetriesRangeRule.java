package com.acme.finance.credit.collateral.batch;

import java.util.ArrayList;
import java.util.List;

public record CappedCollateralRollupRetriesRangeRule(int min, int max) implements CappedCollateralRollupRule {
    @Override
    public List<String> check(CappedCollateralRollup item) {
        int value = item.getRetries();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("retries %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
