package com.acme.finance.spendctl.purchasecard.policy;

import java.util.ArrayList;
import java.util.List;

public final class PendingPurchaseCardPolicyRules {
    private PendingPurchaseCardPolicyRules() {}

    public static PendingPurchaseCardPolicyValidator defaultPendingPurchaseCardPolicyValidator() {
        return new PendingPurchaseCardPolicyValidator(
                new ArrayList<>(List.of(
                        new PendingPurchaseCardPolicyDurationMinutesRangeRule(120, 86400),
                        new PendingPurchaseCardPolicyCodeLengthRule(120),
                        new PendingPurchaseCardPolicyLabelLengthRule(1000),
                        new PendingPurchaseCardPolicyAllowedLabelRule(new ArrayList<>(List.of("legacy", "regional", "primary"))))));
    }
}
