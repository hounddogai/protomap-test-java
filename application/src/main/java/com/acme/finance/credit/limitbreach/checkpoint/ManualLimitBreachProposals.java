package com.acme.finance.credit.limitbreach.checkpoint;

import java.util.HashMap;

public final class ManualLimitBreachProposals {
    private ManualLimitBreachProposals() {}

    /** Starts a manual limit breach proposal in status draft. */
    public static ManualLimitBreachProposal newManualLimitBreachProposal(String code, String label) {
        return new ManualLimitBreachProposal(
                code,
                label,
                "",
                "",
                new HashMap<>(),
                "",
                "",
                0.0,
                0.0,
                0,
                ManualLimitBreachProposalStatus.DRAFT);
    }
}
