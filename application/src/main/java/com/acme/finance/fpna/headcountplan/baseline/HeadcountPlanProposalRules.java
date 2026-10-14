package com.acme.finance.fpna.headcountplan.baseline;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanProposalRules {
    private HeadcountPlanProposalRules() {}

    public static HeadcountPlanProposalValidator defaultHeadcountPlanProposalValidator() {
        return new HeadcountPlanProposalValidator(
                new ArrayList<>(List.of(
                        new HeadcountPlanProposalCategoryLengthRule(16),
                        new HeadcountPlanProposalRequiredCategoryRule("headcount plan proposal needs an entry"),
                        new HeadcountPlanProposalNameLengthRule(3600),
                        new HeadcountPlanProposalCodePrefixRule("OPS"),
                        new HeadcountPlanProposalTenorDaysRangeRule(255, 3600))));
    }
}
