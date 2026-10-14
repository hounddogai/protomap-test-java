package com.acme.finance.investor.fund.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FundSlotWorkflows {
    private FundSlotWorkflows() {}

    public static FundSlotCoordinator newFundSlotCoordinator(FundSlotStore store, Clock clock) {
        return new FundSlotCoordinator(store, FundSlotRules.defaultFundSlotValidator(), clock, new ArrayList<>());
    }
}
