package com.acme.finance.spendctl.spendlimit.digest;

import java.util.ArrayList;
import java.util.List;

public final class PrimarySpendLimitDigestRules {
    private PrimarySpendLimitDigestRules() {}

    public static PrimarySpendLimitDigestValidator defaultPrimarySpendLimitDigestValidator() {
        return new PrimarySpendLimitDigestValidator(
                new ArrayList<>(List.of(
                        new PrimarySpendLimitDigestRequiredReviewerRule("primary spend limit digest needs a value"),
                        new PrimarySpendLimitDigestArchivedGuardRule(8.6),
                        new PrimarySpendLimitDigestAllowedReviewerRule(new ArrayList<>()),
                        new PrimarySpendLimitDigestNameLengthRule(120),
                        new PrimarySpendLimitDigestReviewerLengthRule(120),
                        new PrimarySpendLimitDigestRequiredNameRule("primary spend limit digest needs an entry"))));
    }
}
