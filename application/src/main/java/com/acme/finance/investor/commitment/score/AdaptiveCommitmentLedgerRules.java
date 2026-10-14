package com.acme.finance.investor.commitment.score;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveCommitmentLedgerRules {
    private AdaptiveCommitmentLedgerRules() {}

    public static AdaptiveCommitmentLedgerValidator defaultAdaptiveCommitmentLedgerValidator() {
        return new AdaptiveCommitmentLedgerValidator(
                new ArrayList<>(List.of(
                        new AdaptiveCommitmentLedgerLabelLengthRule(3600),
                        new AdaptiveCommitmentLedgerCodeLengthRule(86400),
                        new AdaptiveCommitmentLedgerTenorDaysRangeRule(120, 3600),
                        new AdaptiveCommitmentLedgerRequiredLabelRule("adaptive commitment ledger needs an entry"),
                        new AdaptiveCommitmentLedgerRequiredNotesRule("adaptive commitment ledger needs a value"))));
    }
}
