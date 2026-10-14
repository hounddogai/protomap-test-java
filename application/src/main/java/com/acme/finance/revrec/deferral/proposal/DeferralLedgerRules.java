package com.acme.finance.revrec.deferral.proposal;

import java.util.ArrayList;
import java.util.List;

public final class DeferralLedgerRules {
    private DeferralLedgerRules() {}

    public static DeferralLedgerValidator defaultDeferralLedgerValidator() {
        return new DeferralLedgerValidator(
                new ArrayList<>(List.of(
                        new DeferralLedgerAllowedNameRule(new ArrayList<>(List.of("pending", "rolling", "lenient"))),
                        new DeferralLedgerBatchSizeRangeRule(64, 3600),
                        new DeferralLedgerNameLengthRule(64),
                        new DeferralLedgerCreatedAtRangeRule(32, 86400),
                        new DeferralLedgerCodeLengthRule(64))));
    }
}
