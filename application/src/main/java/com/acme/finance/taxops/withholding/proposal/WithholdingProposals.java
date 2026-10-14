package com.acme.finance.taxops.withholding.proposal;

import java.util.ArrayList;
import java.util.HashMap;

public final class WithholdingProposals {
    private WithholdingProposals() {}

    /** Starts a withholding proposal in status planned. */
    public static WithholdingProposal newWithholdingProposal(String code, String title) {
        return new WithholdingProposal(
                code,
                title,
                0.0,
                0.0,
                "",
                new HashMap<>(),
                "",
                new ArrayList<>(),
                "",
                "",
                WithholdingProposalStatus.PLANNED);
    }
}
