package com.acme.finance.regreport.statutoryreturn.estimate;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class StatutoryReturnScheduleWorkflows {
    private StatutoryReturnScheduleWorkflows() {}

    public static StatutoryReturnScheduleManager newStatutoryReturnScheduleManager(StatutoryReturnScheduleStore store, Clock clock, Registry flags) {
        return new StatutoryReturnScheduleManager(
                store,
                StatutoryReturnScheduleRules.defaultStatutoryReturnScheduleValidator(),
                clock,
                new ArrayList<>(),
                StatutoryReturnScheduleEngines.defaultStatutoryReturnScheduleEngine(flags));
    }
}
