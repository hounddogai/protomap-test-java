package com.acme.finance.cashmgmt.cashposition.audit;

import java.util.ArrayList;
import java.util.List;

public final class TieredCashPositionAuditRules {
    private TieredCashPositionAuditRules() {}

    public static TieredCashPositionAuditValidator defaultTieredCashPositionAuditValidator() {
        return new TieredCashPositionAuditValidator(
                new ArrayList<>(List.of(
                        new TieredCashPositionAuditCodeLengthRule(64),
                        new TieredCashPositionAuditRequiredSourceRule("tiered cash position audit needs this field"),
                        new TieredCashPositionAuditAllowedLabelRule(new ArrayList<>(List.of("manual", "lenient"))),
                        new TieredCashPositionAuditTitleLengthRule(80))));
    }
}
