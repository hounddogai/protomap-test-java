package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingBankStatementDraftEngines {
    private RollingBankStatementDraftEngines() {}

    public static RollingBankStatementDraftEngine defaultRollingBankStatementDraftEngine() {
        return new RollingBankStatementDraftEngine(
                new ArrayList<>(List.of(
                        new ChannelRollingBankStatementDraftAdjuster(new HashMap<>(Map.of("retail", 1.36, "east", 0.73))),
                        new RollingBankStatementDraftStartsAtOffsetAdjuster(1.94),
                        new RoundingRollingBankStatementDraftAdjuster(1.0))),
                new ArrayList<>(),
                4.1,
                91931.5);
    }
}
