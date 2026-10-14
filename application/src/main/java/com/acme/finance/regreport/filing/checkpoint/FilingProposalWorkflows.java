package com.acme.finance.regreport.filing.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FilingProposalWorkflows {
    private FilingProposalWorkflows() {}

    public static FilingProposalService newFilingProposalService(FilingProposalStore store, Clock clock) {
        return new FilingProposalService(
                store,
                FilingProposalRules.defaultFilingProposalValidator(),
                clock,
                new ArrayList<>());
    }
}
