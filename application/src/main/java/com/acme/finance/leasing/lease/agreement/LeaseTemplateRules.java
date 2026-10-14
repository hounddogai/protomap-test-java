package com.acme.finance.leasing.lease.agreement;

import java.util.ArrayList;
import java.util.List;

public final class LeaseTemplateRules {
    private LeaseTemplateRules() {}

    public static LeaseTemplateValidator defaultLeaseTemplateValidator() {
        return new LeaseTemplateValidator(
                new ArrayList<>(List.of(
                        new LeaseTemplateCodePrefixRule("ACM"),
                        new LeaseTemplateFxRateRangeRule(7.0, 495.5),
                        new LeaseTemplatePinnedGuardRule(8.1),
                        new LeaseTemplateApprovalLimitRangeRule(8.0, 4373.4),
                        new LeaseTemplateSourceLengthRule(3600),
                        new LeaseTemplateAllowedGlAccountRule(new ArrayList<>()))));
    }
}
