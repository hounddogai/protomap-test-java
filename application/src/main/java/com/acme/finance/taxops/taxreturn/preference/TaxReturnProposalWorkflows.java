package com.acme.finance.taxops.taxreturn.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TaxReturnProposalWorkflows {
    private TaxReturnProposalWorkflows() {}

    public static TaxReturnProposalService newTaxReturnProposalService(TaxReturnProposalStore store, Clock clock) {
        return new TaxReturnProposalService(
                store,
                TaxReturnProposalRules.defaultTaxReturnProposalValidator(),
                clock,
                new ArrayList<>());
    }
}
