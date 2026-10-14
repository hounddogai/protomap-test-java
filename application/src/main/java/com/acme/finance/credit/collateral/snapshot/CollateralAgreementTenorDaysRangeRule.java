package com.acme.finance.credit.collateral.snapshot;

import java.util.ArrayList;
import java.util.List;

public record CollateralAgreementTenorDaysRangeRule(int min, int max) implements CollateralAgreementRule {
    @Override
    public List<String> check(CollateralAgreement item) {
        int value = item.getTenorDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tenor days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
