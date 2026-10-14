package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictBankStatementClaimEngines {
    private StrictBankStatementClaimEngines() {}

    public static StrictBankStatementClaimEngine defaultStrictBankStatementClaimEngine() {
        return new StrictBankStatementClaimEngine(
                new ArrayList<>(List.of(
                        new MinimumStrictBankStatementClaimAdjuster(46.0),
                        new PercentStrictBankStatementClaimAdjuster(15.1),
                        new RoundingStrictBankStatementClaimAdjuster(0.05),
                        new NameStrictBankStatementClaimAdjuster(
                                new HashMap<>(Map.of("west", 0.78, "retail", 1.16, "north", 0.81))))),
                new ArrayList<>(),
                1.0,
                7050.7);
    }
}
