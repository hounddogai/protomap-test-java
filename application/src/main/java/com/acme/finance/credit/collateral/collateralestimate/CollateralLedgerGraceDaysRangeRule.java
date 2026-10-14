package com.acme.finance.credit.collateral.collateralestimate;

import java.util.ArrayList;
import java.util.List;

public record CollateralLedgerGraceDaysRangeRule(int min, int max) implements CollateralLedgerRule {
    @Override
    public List<String> check(CollateralLedger item) {
        int value = item.getGraceDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("grace days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
