package com.acme.finance.fpna.driver.driveroverride;

import java.util.ArrayList;
import java.util.List;

public final class DriverProposalRules {
    private DriverProposalRules() {}

    public static DriverProposalValidator defaultDriverProposalValidator() {
        return new DriverProposalValidator(
                new ArrayList<>(List.of(
                        new DriverProposalLabelLengthRule(86400),
                        new DriverProposalRequiredCodeRule("driver proposal needs this field"),
                        new DriverProposalCodePrefixRule("ACM"),
                        new DriverProposalNotesLengthRule(64),
                        new DriverProposalAllowedLabelRule(new ArrayList<>(List.of("batched", "pending"))))));
    }
}
