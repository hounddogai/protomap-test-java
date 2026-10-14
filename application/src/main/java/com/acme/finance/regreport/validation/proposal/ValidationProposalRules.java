package com.acme.finance.regreport.validation.proposal;

import java.util.ArrayList;
import java.util.List;

public final class ValidationProposalRules {
    private ValidationProposalRules() {}

    public static ValidationProposalValidator defaultValidationProposalValidator() {
        return new ValidationProposalValidator(
                new ArrayList<>(List.of(
                        new ValidationProposalRequiredLabelRule("validation proposal needs a value"),
                        new ValidationProposalRequiredRegionRule("validation proposal needs a value"),
                        new ValidationProposalContactEmailLengthRule(255),
                        new ValidationProposalRequiredCodeRule("validation proposal needs this field"),
                        new ValidationProposalCodePrefixRule("Q"))));
    }
}
