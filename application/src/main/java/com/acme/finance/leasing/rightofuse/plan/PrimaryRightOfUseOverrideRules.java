package com.acme.finance.leasing.rightofuse.plan;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryRightOfUseOverrideRules {
    private PrimaryRightOfUseOverrideRules() {}

    public static PrimaryRightOfUseOverrideValidator defaultPrimaryRightOfUseOverrideValidator() {
        return new PrimaryRightOfUseOverrideValidator(
                new ArrayList<>(List.of(
                        new PrimaryRightOfUseOverrideTitleLengthRule(255),
                        new PrimaryRightOfUseOverrideAllowedPhoneRule(new ArrayList<>(List.of("regional"))),
                        new PrimaryRightOfUseOverrideRequiredEntityCodeRule("primary right of use override needs this field"),
                        new PrimaryRightOfUseOverridePhoneLengthRule(16),
                        new PrimaryRightOfUseOverrideCodeLengthRule(120))));
    }
}
