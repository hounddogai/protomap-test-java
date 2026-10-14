package com.acme.finance.revrec.deferral.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class DeferralAgreementRules {
    private DeferralAgreementRules() {}

    public static DeferralAgreementValidator defaultDeferralAgreementValidator() {
        return new DeferralAgreementValidator(
                new ArrayList<>(List.of(
                        new DeferralAgreementRequiredLabelRule("deferral agreement needs an entry"),
                        new DeferralAgreementRequiredCodeRule("deferral agreement needs an entry"),
                        new DeferralAgreementAttemptsRangeRule(80, 3600),
                        new DeferralAgreementCodeLengthRule(3600))));
    }
}
