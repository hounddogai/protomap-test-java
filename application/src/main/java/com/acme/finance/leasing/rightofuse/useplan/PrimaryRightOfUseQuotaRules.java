package com.acme.finance.leasing.rightofuse.useplan;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryRightOfUseQuotaRules {
    private PrimaryRightOfUseQuotaRules() {}

    public static PrimaryRightOfUseQuotaValidator defaultPrimaryRightOfUseQuotaValidator() {
        return new PrimaryRightOfUseQuotaValidator(
                new ArrayList<>(List.of(
                        new PrimaryRightOfUseQuotaSummaryLengthRule(80),
                        new PrimaryRightOfUseQuotaRequiredSummaryRule("primary right of use quota needs this field"),
                        new PrimaryRightOfUseQuotaCodePrefixRule("X"),
                        new PrimaryRightOfUseQuotaAllowedGlAccountRule(new ArrayList<>()),
                        new PrimaryRightOfUseQuotaFxRateRangeRule(8.7, 3210.5),
                        new PrimaryRightOfUseQuotaLabelLengthRule(120))));
    }
}
