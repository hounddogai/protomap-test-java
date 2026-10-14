package com.acme.finance.credit.creditline.score;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineManifestRules {
    private CreditLineManifestRules() {}

    public static CreditLineManifestValidator defaultCreditLineManifestValidator() {
        return new CreditLineManifestValidator(
                new ArrayList<>(List.of(
                        new CreditLineManifestRequiredLabelRule("credit line manifest needs this field"),
                        new CreditLineManifestChecksumLengthRule(255),
                        new CreditLineManifestAllowedChecksumRule(new ArrayList<>()),
                        new CreditLineManifestRequiredChecksumRule("credit line manifest needs this field"),
                        new CreditLineManifestCodePrefixRule("ACM"),
                        new CreditLineManifestCodeLengthRule(3600))));
    }
}
