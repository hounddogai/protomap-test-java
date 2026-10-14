package com.acme.finance.investor.capitalcall.ledger;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallScoreRules {
    private CapitalCallScoreRules() {}

    public static CapitalCallScoreValidator defaultCapitalCallScoreValidator() {
        return new CapitalCallScoreValidator(
                new ArrayList<>(List.of(
                        new CapitalCallScoreApprovedGuardRule(7.0),
                        new CapitalCallScoreAllowedChecksumRule(new ArrayList<>(List.of("global", "tiered"))),
                        new CapitalCallScoreCodeLengthRule(64))));
    }
}
