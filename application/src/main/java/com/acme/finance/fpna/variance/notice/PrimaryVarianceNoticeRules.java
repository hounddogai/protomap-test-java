package com.acme.finance.fpna.variance.notice;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryVarianceNoticeRules {
    private PrimaryVarianceNoticeRules() {}

    public static PrimaryVarianceNoticeValidator defaultPrimaryVarianceNoticeValidator() {
        return new PrimaryVarianceNoticeValidator(
                new ArrayList<>(List.of(
                        new PrimaryVarianceNoticeRequiredTitleRule("primary variance notice needs an entry"),
                        new PrimaryVarianceNoticeSourceLengthRule(86400),
                        new PrimaryVarianceNoticeAllowedGlAccountRule(new ArrayList<>(List.of("rolling"))))));
    }
}
