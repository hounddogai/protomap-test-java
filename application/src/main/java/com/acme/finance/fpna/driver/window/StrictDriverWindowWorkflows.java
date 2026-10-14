package com.acme.finance.fpna.driver.window;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class StrictDriverWindowWorkflows {
    private StrictDriverWindowWorkflows() {}

    public static StrictDriverWindowDesk newStrictDriverWindowDesk(StrictDriverWindowStore store, Clock clock, Registry flags) {
        return new StrictDriverWindowDesk(
                store,
                StrictDriverWindowRules.defaultStrictDriverWindowValidator(),
                clock,
                new ArrayList<>(),
                StrictDriverWindowEngines.defaultStrictDriverWindowEngine(flags));
    }
}
