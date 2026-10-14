package com.acme.finance.closeops.elimination.eliminationcycle;

import java.util.ArrayList;
import java.util.List;

public final class EliminationAgreementRules {
    private EliminationAgreementRules() {}

    public static EliminationAgreementValidator defaultEliminationAgreementValidator() {
        return new EliminationAgreementValidator(
                new ArrayList<>(List.of(
                        new EliminationAgreementRequiredTitleRule("elimination agreement needs this field"),
                        new EliminationAgreementRetriesRangeRule(64, 255),
                        new EliminationAgreementRequiredCodeRule("elimination agreement needs this field"),
                        new EliminationAgreementCodeLengthRule(64))));
    }
}
