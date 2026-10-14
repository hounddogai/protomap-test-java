package com.acme.finance.closeops.accrual.accrualassignment;

import java.util.ArrayList;
import java.util.List;

public final class ManualAccrualDigestRules {
    private ManualAccrualDigestRules() {}

    public static ManualAccrualDigestValidator defaultManualAccrualDigestValidator() {
        return new ManualAccrualDigestValidator(
                new ArrayList<>(List.of(
                        new ManualAccrualDigestAllowedCodeRule(new ArrayList<>(List.of("manual", "capped"))),
                        new ManualAccrualDigestRequiredNameRule("manual accrual digest needs an entry"),
                        new ManualAccrualDigestDescriptionLengthRule(16),
                        new ManualAccrualDigestRequiredDescriptionRule("manual accrual digest needs this field"),
                        new ManualAccrualDigestCodePrefixRule("ACM"),
                        new ManualAccrualDigestCodeLengthRule(32))));
    }
}
