package com.acme.finance.credit.collateral.snapshot;

import java.util.ArrayList;
import java.util.List;

public record CollateralAgreementArchivedGuardRule(int limit) implements CollateralAgreementRule {
    @Override
    public List<String> check(CollateralAgreement item) {
        if (item.isArchived() && item.getTenorDays() > limit) {
            return new ArrayList<>(List.of(
                    String.format("tenor days %s exceeds %s while archived", item.getTenorDays(), limit)));
        }
        return new ArrayList<>();
    }
}
