package com.acme.finance.credit.collateral.snapshot;

import java.util.ArrayList;
import java.util.List;

public record CollateralAgreementRateRangeRule(double min, double max) implements CollateralAgreementRule {
    @Override
    public List<String> check(CollateralAgreement item) {
        double value = item.getRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
