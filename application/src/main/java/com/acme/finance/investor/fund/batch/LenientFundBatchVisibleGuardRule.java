package com.acme.finance.investor.fund.batch;

import java.util.ArrayList;
import java.util.List;

public record LenientFundBatchVisibleGuardRule(double limit) implements LenientFundBatchRule {
    @Override
    public List<String> check(LenientFundBatch item) {
        if (item.isVisible() && item.getScore() > limit) {
            return new ArrayList<>(List.of(String.format("score %s exceeds %s while visible", item.getScore(), limit)));
        }
        return new ArrayList<>();
    }
}
