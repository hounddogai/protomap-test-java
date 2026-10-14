package com.acme.finance.leasing.renewal.renewalproposal;

import java.util.ArrayList;
import java.util.List;

public final class GlobalRenewalProposalRules {
    private GlobalRenewalProposalRules() {}

    public static GlobalRenewalProposalValidator defaultGlobalRenewalProposalValidator() {
        return new GlobalRenewalProposalValidator(
                new ArrayList<>(List.of(
                        new GlobalRenewalProposalCountryLengthRule(16),
                        new GlobalRenewalProposalAllowedRegionRule(new ArrayList<>(List.of("pending", "legacy"))),
                        new GlobalRenewalProposalCodeLengthRule(16),
                        new GlobalRenewalProposalPrincipalRangeRule(8.2, 1581.1),
                        new GlobalRenewalProposalRequiredNameRule("global renewal proposal needs a value"),
                        new GlobalRenewalProposalRequiredCountryRule("global renewal proposal needs a value"))));
    }
}
