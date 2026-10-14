package com.acme.finance.closeops.accrual.digest;

import java.util.ArrayList;
import java.util.List;

public record LenientAccrualDigestMinimumRangeRule(double min, double max) implements LenientAccrualDigestRule {
    @Override
    public List<String> check(LenientAccrualDigest item) {
        double value = item.getMinimum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("minimum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
