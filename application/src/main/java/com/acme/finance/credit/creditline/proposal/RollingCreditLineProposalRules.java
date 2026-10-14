package com.acme.finance.credit.creditline.proposal;

import java.util.ArrayList;
import java.util.List;

public final class RollingCreditLineProposalRules {
    private RollingCreditLineProposalRules() {}

    public static RollingCreditLineProposalValidator defaultRollingCreditLineProposalValidator() {
        return new RollingCreditLineProposalValidator(
                new ArrayList<>(List.of(
                        new RollingCreditLineProposalVersionRangeRule(32, 80),
                        new RollingCreditLineProposalAllowedOwnerIdRule(
                                new ArrayList<>(List.of("default", "pending", "pending"))),
                        new RollingCreditLineProposalCodePrefixRule("Q"))));
    }
}
