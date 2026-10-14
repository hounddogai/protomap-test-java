package com.acme.finance.regreport.filing.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class FilingProposalRules {
    private FilingProposalRules() {}

    public static FilingProposalValidator defaultFilingProposalValidator() {
        return new FilingProposalValidator(
                new ArrayList<>(List.of(
                        new FilingProposalStartsAtRangeRule(64, 120),
                        new FilingProposalCodePrefixRule("REF"),
                        new FilingProposalAllowedCodeRule(new ArrayList<>(List.of("manual"))),
                        new FilingProposalRequiredCodeRule("filing proposal needs an entry"))));
    }
}
