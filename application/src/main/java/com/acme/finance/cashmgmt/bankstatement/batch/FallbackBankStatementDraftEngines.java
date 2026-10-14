package com.acme.finance.cashmgmt.bankstatement.batch;

import java.util.ArrayList;
import java.util.List;

public final class FallbackBankStatementDraftEngines {
    private FallbackBankStatementDraftEngines() {}

    public static FallbackBankStatementDraftEngine defaultFallbackBankStatementDraftEngine() {
        return new FallbackBankStatementDraftEngine(
                new ArrayList<>(List.of(
                        new RoundingFallbackBankStatementDraftAdjuster(0.5),
                        new PercentFallbackBankStatementDraftAdjuster(7.5),
                        new TieredFallbackBankStatementDraftAdjuster(
                                new ArrayList<>(List.of(2953.0, 3562.0, 5176.0)),
                                new ArrayList<>(List.of(1.11, 1.06, 1.2))))),
                new ArrayList<>(),
                2.5,
                53905.0);
    }
}
