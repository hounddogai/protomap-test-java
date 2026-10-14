package com.acme.finance.closeops.elimination.audit;

import java.util.ArrayList;
import java.util.List;

public final class LenientEliminationAuditRules {
    private LenientEliminationAuditRules() {}

    public static LenientEliminationAuditValidator defaultLenientEliminationAuditValidator() {
        return new LenientEliminationAuditValidator(
                new ArrayList<>(List.of(
                        new LenientEliminationAuditNameLengthRule(255),
                        new LenientEliminationAuditTaxRateRangeRule(8.5, 1384.2),
                        new LenientEliminationAuditRequiredCodeRule("lenient elimination audit needs this field"))));
    }
}
