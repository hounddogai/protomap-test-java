package com.acme.finance.regreport.filing.quota;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FilingTierWorkflows {
    private FilingTierWorkflows() {}

    public static FilingTierDesk newFilingTierDesk(FilingTierStore store, Clock clock, Registry flags) {
        return new FilingTierDesk(
                store,
                FilingTierRules.defaultFilingTierValidator(),
                clock,
                new ArrayList<>(),
                FilingTierEngines.defaultFilingTierEngine(flags));
    }
}
