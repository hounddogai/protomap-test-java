package com.acme.finance.credit.exposure.proposal;

import java.util.ArrayList;
import java.util.List;

public final class ExposureProposalRules {
    private ExposureProposalRules() {}

    public static ExposureProposalValidator defaultExposureProposalValidator() {
        return new ExposureProposalValidator(
                new ArrayList<>(List.of(
                        new ExposureProposalRequiredLabelRule("exposure proposal needs an entry"),
                        new ExposureProposalCodeLengthRule(120),
                        new ExposureProposalRetriesRangeRule(120, 1000))));
    }
}
