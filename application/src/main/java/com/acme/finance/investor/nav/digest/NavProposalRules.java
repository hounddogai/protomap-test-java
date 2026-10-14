package com.acme.finance.investor.nav.digest;

import java.util.ArrayList;
import java.util.List;

public final class NavProposalRules {
    private NavProposalRules() {}

    public static NavProposalValidator defaultNavProposalValidator() {
        return new NavProposalValidator(
                new ArrayList<>(List.of(
                        new NavProposalValueDateRangeRule(1000, 1000),
                        new NavProposalSequenceRangeRule(120, 86400),
                        new NavProposalCodePrefixRule("OPS"),
                        new NavProposalAllowedCodeRule(new ArrayList<>()),
                        new NavProposalRequiredTitleRule("nav proposal needs an entry"),
                        new NavProposalEndsAtRangeRule(16, 32))));
    }
}
