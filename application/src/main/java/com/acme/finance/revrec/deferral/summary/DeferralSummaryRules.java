package com.acme.finance.revrec.deferral.summary;

import java.util.ArrayList;
import java.util.List;

public final class DeferralSummaryRules {
    private DeferralSummaryRules() {}

    public static DeferralSummaryValidator defaultDeferralSummaryValidator() {
        return new DeferralSummaryValidator(
                new ArrayList<>(List.of(
                        new DeferralSummaryRequiredCodeRule("deferral summary needs an entry"),
                        new DeferralSummaryAllowedLabelRule(new ArrayList<>(List.of("global", "scheduled", "adaptive"))),
                        new DeferralSummaryLedgerCodeLengthRule(16),
                        new DeferralSummaryChecksumLengthRule(80),
                        new DeferralSummaryLabelLengthRule(64))));
    }
}
