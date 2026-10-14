package com.acme.finance.regreport.statutoryreturn.request;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SeasonalStatutoryReturnRequestWorkflows {
    private SeasonalStatutoryReturnRequestWorkflows() {}

    public static SeasonalStatutoryReturnRequestManager newSeasonalStatutoryReturnRequestManager(SeasonalStatutoryReturnRequestStore store, Clock clock) {
        return new SeasonalStatutoryReturnRequestManager(
                store,
                SeasonalStatutoryReturnRequestRules.defaultSeasonalStatutoryReturnRequestValidator(),
                clock,
                new ArrayList<>());
    }
}
