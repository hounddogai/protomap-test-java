package com.acme.finance.taxops.withholding.review;

import java.util.ArrayList;
import java.util.List;

public final class GlobalWithholdingDigestRules {
    private GlobalWithholdingDigestRules() {}

    public static GlobalWithholdingDigestValidator defaultGlobalWithholdingDigestValidator() {
        return new GlobalWithholdingDigestValidator(
                new ArrayList<>(List.of(
                        new GlobalWithholdingDigestCodeLengthRule(16),
                        new GlobalWithholdingDigestAllowedCodeRule(new ArrayList<>(List.of("default", "weighted"))),
                        new GlobalWithholdingDigestCodePrefixRule("X"),
                        new GlobalWithholdingDigestTitleLengthRule(255),
                        new GlobalWithholdingDigestActiveGuardRule(8.2))));
    }
}
