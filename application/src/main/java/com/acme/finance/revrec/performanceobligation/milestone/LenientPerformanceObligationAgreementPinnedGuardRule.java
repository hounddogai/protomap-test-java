package com.acme.finance.revrec.performanceobligation.milestone;

import java.util.ArrayList;
import java.util.List;

public record LenientPerformanceObligationAgreementPinnedGuardRule(
        int limit) implements LenientPerformanceObligationAgreementRule {
    @Override
    public List<String> check(LenientPerformanceObligationAgreement item) {
        if (item.isPinned() && item.getBatchSize() > limit) {
            return new ArrayList<>(List.of(
                    String.format("batch size %s exceeds %s while pinned", item.getBatchSize(), limit)));
        }
        return new ArrayList<>();
    }
}
