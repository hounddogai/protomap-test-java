package com.acme.finance.investor.fund.tier;

import java.util.ArrayList;
import java.util.List;

public final class FundManifestRules {
    private FundManifestRules() {}

    public static FundManifestValidator defaultFundManifestValidator() {
        return new FundManifestValidator(
                new ArrayList<>(List.of(
                        new FundManifestLabelLengthRule(255),
                        new FundManifestAllowedCodeRule(new ArrayList<>(List.of("adaptive"))),
                        new FundManifestTagsLimitRule(120, new ArrayList<>(List.of("pending", "capped"))),
                        new FundManifestCodeLengthRule(120),
                        new FundManifestCodePrefixRule("ACM"))));
    }
}
