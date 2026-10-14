package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveBankStatementQuotaEngines {
    private AdaptiveBankStatementQuotaEngines() {}

    public static AdaptiveBankStatementQuotaEngine defaultAdaptiveBankStatementQuotaEngine() {
        return new AdaptiveBankStatementQuotaEngine(
                new ArrayList<>(List.of(
                        new TieredAdaptiveBankStatementQuotaAdjuster(
                                new ArrayList<>(List.of(518.0, 6717.0)),
                                new ArrayList<>(List.of(1.17, 1.09))),
                        new RoundingAdaptiveBankStatementQuotaAdjuster(0.05),
                        new MinimumAdaptiveBankStatementQuotaAdjuster(39.6),
                        new PercentAdaptiveBankStatementQuotaAdjuster(5.1))),
                new ArrayList<>(),
                2.6,
                97293.3);
    }
}
