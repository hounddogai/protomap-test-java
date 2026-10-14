package com.acme.finance.investor.fund.agreement;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PendingFundSlotWorkflows {
    private PendingFundSlotWorkflows() {}

    public static PendingFundSlotManager newPendingFundSlotManager(PendingFundSlotStore store, Clock clock, Registry flags) {
        return new PendingFundSlotManager(
                store,
                PendingFundSlotRules.defaultPendingFundSlotValidator(),
                clock,
                new ArrayList<>(),
                PendingFundSlotEngines.defaultPendingFundSlotEngine(flags));
    }
}
