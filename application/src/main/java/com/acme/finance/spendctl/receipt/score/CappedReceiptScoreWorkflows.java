package com.acme.finance.spendctl.receipt.score;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CappedReceiptScoreWorkflows {
    private CappedReceiptScoreWorkflows() {}

    public static CappedReceiptScoreCoordinator newCappedReceiptScoreCoordinator(CappedReceiptScoreStore store, Clock clock) {
        return new CappedReceiptScoreCoordinator(
                store,
                CappedReceiptScoreRules.defaultCappedReceiptScoreValidator(),
                clock,
                new ArrayList<>(),
                CappedReceiptScoreEngines.defaultCappedReceiptScoreEngine());
    }
}
