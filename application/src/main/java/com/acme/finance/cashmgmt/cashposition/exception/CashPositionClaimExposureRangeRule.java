package com.acme.finance.cashmgmt.cashposition.exception;

import java.util.ArrayList;
import java.util.List;

public record CashPositionClaimExposureRangeRule(double min, double max) implements CashPositionClaimRule {
    @Override
    public List<String> check(CashPositionClaim item) {
        double value = item.getExposure();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("exposure %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("exposure %s is above %s", value, max));
        }
        return problems;
    }
}
