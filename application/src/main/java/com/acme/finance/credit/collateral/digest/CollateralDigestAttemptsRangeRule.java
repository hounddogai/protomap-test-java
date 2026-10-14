package com.acme.finance.credit.collateral.digest;

import java.util.ArrayList;
import java.util.List;

public record CollateralDigestAttemptsRangeRule(int min, int max) implements CollateralDigestRule {
    @Override
    public List<String> check(CollateralDigest item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
