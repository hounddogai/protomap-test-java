package com.acme.finance.fpna.driver.rule;

import java.util.ArrayList;
import java.util.List;

public final class StrictDriverLedgerRules {
    private StrictDriverLedgerRules() {}

    public static StrictDriverLedgerValidator defaultStrictDriverLedgerValidator() {
        return new StrictDriverLedgerValidator(
                new ArrayList<>(List.of(
                        new StrictDriverLedgerChannelLengthRule(16),
                        new StrictDriverLedgerAllowedCodeRule(new ArrayList<>(List.of("regional", "weighted"))),
                        new StrictDriverLedgerCodePrefixRule("OPS"))));
    }
}
