package com.acme.finance.leasing.amortization.reservation;

import java.util.ArrayList;
import java.util.List;

public final class TieredAmortizationAuditRules {
    private TieredAmortizationAuditRules() {}

    public static TieredAmortizationAuditValidator defaultTieredAmortizationAuditValidator() {
        return new TieredAmortizationAuditValidator(
                new ArrayList<>(List.of(
                        new TieredAmortizationAuditCodeLengthRule(80),
                        new TieredAmortizationAuditRequiredTitleRule("tiered amortization audit needs this field"),
                        new TieredAmortizationAuditQuantityRangeRule(3600, 86400),
                        new TieredAmortizationAuditCodePrefixRule("X"),
                        new TieredAmortizationAuditActiveGuardRule(7.9),
                        new TieredAmortizationAuditDiscountRangeRule(0.0, 4711.2))));
    }
}
