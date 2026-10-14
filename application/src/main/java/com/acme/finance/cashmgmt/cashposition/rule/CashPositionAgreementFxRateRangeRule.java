package com.acme.finance.cashmgmt.cashposition.rule;

import java.util.ArrayList;
import java.util.List;

public record CashPositionAgreementFxRateRangeRule(double min, double max) implements CashPositionAgreementRule {
    @Override
    public List<String> check(CashPositionAgreement item) {
        double value = item.getFxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("fx rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
