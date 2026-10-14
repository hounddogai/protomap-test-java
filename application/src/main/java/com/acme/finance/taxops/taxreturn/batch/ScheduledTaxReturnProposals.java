package com.acme.finance.taxops.taxreturn.batch;

import java.util.ArrayList;

public final class ScheduledTaxReturnProposals {
    private ScheduledTaxReturnProposals() {}

    /** Starts a scheduled tax return proposal in status proposed. */
    public static ScheduledTaxReturnProposal newScheduledTaxReturnProposal(String code, String title) {
        return new ScheduledTaxReturnProposal(
                code,
                title,
                "",
                0.0,
                0,
                new ArrayList<>(),
                0.0,
                ScheduledTaxReturnProposalStatus.PROPOSED);
    }
}
