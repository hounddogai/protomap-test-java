package com.acme.finance.taxops.provision.provisionprofile;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionNoticeRules {
    private ProvisionNoticeRules() {}

    public static ProvisionNoticeValidator defaultProvisionNoticeValidator() {
        return new ProvisionNoticeValidator(
                new ArrayList<>(List.of(
                        new ProvisionNoticeCodeLengthRule(3600),
                        new ProvisionNoticeVisibleGuardRule(255),
                        new ProvisionNoticeLabelLengthRule(120),
                        new ProvisionNoticeRequiredLabelRule("provision notice needs a value"),
                        new ProvisionNoticeCostRangeRule(6.7, 2284.0),
                        new ProvisionNoticeAllowedCodeRule(new ArrayList<>(List.of("rolling", "pending", "scheduled"))))));
    }
}
