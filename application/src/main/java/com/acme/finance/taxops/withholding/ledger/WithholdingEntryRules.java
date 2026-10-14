package com.acme.finance.taxops.withholding.ledger;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingEntryRules {
    private WithholdingEntryRules() {}

    public static WithholdingEntryValidator defaultWithholdingEntryValidator() {
        return new WithholdingEntryValidator(
                new ArrayList<>(List.of(
                        new WithholdingEntryLimitRangeRule(64, 86400),
                        new WithholdingEntryCodeLengthRule(255),
                        new WithholdingEntryVisibleGuardRule(64))));
    }
}
