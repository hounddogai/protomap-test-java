package com.acme.finance.revrec.deferral.notice;

import java.util.ArrayList;
import java.util.List;

public final class DeferralNoticeRules {
    private DeferralNoticeRules() {}

    public static DeferralNoticeValidator defaultDeferralNoticeValidator() {
        return new DeferralNoticeValidator(
                new ArrayList<>(List.of(
                        new DeferralNoticeAllowedLabelRule(new ArrayList<>(List.of("batched", "fallback", "manual"))),
                        new DeferralNoticePinnedGuardRule(1.7),
                        new DeferralNoticeRequiredUnitRule("deferral notice needs this field"))));
    }
}
