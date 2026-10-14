package com.acme.finance.closeops.periodclose.agreement;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseAgreementBatchSizeRangeRule(int min, int max) implements PeriodCloseAgreementRule {
    @Override
    public List<String> check(PeriodCloseAgreement item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
