package com.acme.finance.taxops.withholding.claim;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingClaimRules {
    private WithholdingClaimRules() {}

    public static WithholdingClaimValidator defaultWithholdingClaimValidator() {
        return new WithholdingClaimValidator(
                new ArrayList<>(List.of(
                        new WithholdingClaimCodeLengthRule(120),
                        new WithholdingClaimCodePrefixRule("REF"),
                        new WithholdingClaimEntityCodeLengthRule(86400),
                        new WithholdingClaimTitleLengthRule(86400),
                        new WithholdingClaimLedgerCodeLengthRule(80),
                        new WithholdingClaimRequiredTitleRule("withholding claim needs this field"))));
    }
}
