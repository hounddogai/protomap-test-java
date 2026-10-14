package com.acme.finance.closeops.elimination.eliminationledger;

import java.util.ArrayList;
import java.util.List;

public final class EliminationClaimRules {
    private EliminationClaimRules() {}

    public static EliminationClaimValidator defaultEliminationClaimValidator() {
        return new EliminationClaimValidator(
                new ArrayList<>(List.of(
                        new EliminationClaimRequiredLocaleRule("elimination claim needs this field"),
                        new EliminationClaimCodePrefixRule("X"),
                        new EliminationClaimAllowedCodeRule(new ArrayList<>()),
                        new EliminationClaimLocaleLengthRule(3600),
                        new EliminationClaimCodeLengthRule(32))));
    }
}
