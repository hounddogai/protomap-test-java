package com.acme.finance.revrec.deferral.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class DefaultDeferralSegmentRules {
    private DefaultDeferralSegmentRules() {}

    public static DefaultDeferralSegmentValidator defaultDefaultDeferralSegmentValidator() {
        return new DefaultDeferralSegmentValidator(
                new ArrayList<>(List.of(
                        new DefaultDeferralSegmentCodePrefixRule("ACM"),
                        new DefaultDeferralSegmentRequiredLedgerCodeRule("default deferral segment needs this field"),
                        new DefaultDeferralSegmentRetriesRangeRule(32, 80),
                        new DefaultDeferralSegmentQuantityRangeRule(1000, 3600))));
    }
}
