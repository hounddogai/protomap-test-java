package com.acme.finance.taxops.provision.summary;

import java.util.ArrayList;
import java.util.List;

public final class GlobalProvisionBaselineRules {
    private GlobalProvisionBaselineRules() {}

    public static GlobalProvisionBaselineValidator defaultGlobalProvisionBaselineValidator() {
        return new GlobalProvisionBaselineValidator(
                new ArrayList<>(List.of(
                        new GlobalProvisionBaselineTitleLengthRule(255),
                        new GlobalProvisionBaselineOwnerIdLengthRule(64),
                        new GlobalProvisionBaselineRequiredNotesRule("global provision baseline needs a value"))));
    }
}
