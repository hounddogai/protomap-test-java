package com.acme.finance.spendctl.policybreach.ledger;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachProposalRules {
    private PolicyBreachProposalRules() {}

    public static PolicyBreachProposalValidator defaultPolicyBreachProposalValidator() {
        return new PolicyBreachProposalValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachProposalTitleLengthRule(80),
                        new PolicyBreachProposalVersionRangeRule(32, 3600),
                        new PolicyBreachProposalBookingDateRangeRule(255, 86400))));
    }
}
