package com.acme.finance.regreport.statutoryreturn.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StatutoryReturnMilestoneWorkflows {
    private StatutoryReturnMilestoneWorkflows() {}

    public static StatutoryReturnMilestoneDesk newStatutoryReturnMilestoneDesk(StatutoryReturnMilestoneStore store, Clock clock) {
        return new StatutoryReturnMilestoneDesk(
                store,
                StatutoryReturnMilestoneRules.defaultStatutoryReturnMilestoneValidator(),
                clock,
                new ArrayList<>(),
                StatutoryReturnMilestoneEngines.defaultStatutoryReturnMilestoneEngine());
    }
}
