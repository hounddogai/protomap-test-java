package com.acme.finance.revrec.deferral.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class RollingDeferralAdjustmentRules {
    private RollingDeferralAdjustmentRules() {}

    public static RollingDeferralAdjustmentValidator defaultRollingDeferralAdjustmentValidator() {
        return new RollingDeferralAdjustmentValidator(
                new ArrayList<>(List.of(
                        new RollingDeferralAdjustmentRequiredInvoiceRefRule("rolling deferral adjustment needs this field"),
                        new RollingDeferralAdjustmentRequiredLabelRule("rolling deferral adjustment needs this field"),
                        new RollingDeferralAdjustmentAllowedLabelRule(new ArrayList<>(List.of("legacy"))),
                        new RollingDeferralAdjustmentRequiredCostCenterRule("rolling deferral adjustment needs a value"))));
    }
}
