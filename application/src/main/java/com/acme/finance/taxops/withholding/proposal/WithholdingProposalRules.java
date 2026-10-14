package com.acme.finance.taxops.withholding.proposal;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingProposalRules {
    private WithholdingProposalRules() {}

    public static WithholdingProposalValidator defaultWithholdingProposalValidator() {
        return new WithholdingProposalValidator(
                new ArrayList<>(List.of(
                        new WithholdingProposalAllowedCountryRule(new ArrayList<>()),
                        new WithholdingProposalExposureRangeRule(4.0, 4642.0),
                        new WithholdingProposalCodePrefixRule("OPS"),
                        new WithholdingProposalTitleLengthRule(80),
                        new WithholdingProposalCodeLengthRule(32),
                        new WithholdingProposalRequiredCodeRule("withholding proposal needs a value"))));
    }
}
