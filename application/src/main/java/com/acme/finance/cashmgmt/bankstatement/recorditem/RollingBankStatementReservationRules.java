package com.acme.finance.cashmgmt.bankstatement.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class RollingBankStatementReservationRules {
    private RollingBankStatementReservationRules() {}

    public static RollingBankStatementReservationValidator defaultRollingBankStatementReservationValidator() {
        return new RollingBankStatementReservationValidator(
                new ArrayList<>(List.of(
                        new RollingBankStatementReservationPrincipalRangeRule(7.9, 3681.6),
                        new RollingBankStatementReservationNameLengthRule(32),
                        new RollingBankStatementReservationApprovedGuardRule(7.9),
                        new RollingBankStatementReservationAllowedCodeRule(new ArrayList<>(List.of("batched"))),
                        new RollingBankStatementReservationSummaryLengthRule(80))));
    }
}
