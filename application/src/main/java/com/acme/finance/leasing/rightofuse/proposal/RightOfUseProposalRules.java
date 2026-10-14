package com.acme.finance.leasing.rightofuse.proposal;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseProposalRules {
    private RightOfUseProposalRules() {}

    public static RightOfUseProposalValidator defaultRightOfUseProposalValidator() {
        return new RightOfUseProposalValidator(
                new ArrayList<>(List.of(
                        new RightOfUseProposalQuantityRangeRule(32, 255),
                        new RightOfUseProposalNameLengthRule(3600),
                        new RightOfUseProposalAllowedNameRule(new ArrayList<>(List.of("adaptive"))),
                        new RightOfUseProposalInterestRateRangeRule(4.0, 4056.3))));
    }
}
