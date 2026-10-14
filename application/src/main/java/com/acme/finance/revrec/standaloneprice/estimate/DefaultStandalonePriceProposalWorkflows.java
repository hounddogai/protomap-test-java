package com.acme.finance.revrec.standaloneprice.estimate;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class DefaultStandalonePriceProposalWorkflows {
    private DefaultStandalonePriceProposalWorkflows() {}

    public static DefaultStandalonePriceProposalDesk newDefaultStandalonePriceProposalDesk(DefaultStandalonePriceProposalStore store, Clock clock, Registry flags) {
        return new DefaultStandalonePriceProposalDesk(
                store,
                DefaultStandalonePriceProposalRules.defaultDefaultStandalonePriceProposalValidator(),
                clock,
                new ArrayList<>(),
                DefaultStandalonePriceProposalEngines.defaultDefaultStandalonePriceProposalEngine(flags));
    }
}
