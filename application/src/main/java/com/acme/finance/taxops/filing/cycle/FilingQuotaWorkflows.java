package com.acme.finance.taxops.filing.cycle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FilingQuotaWorkflows {
    private FilingQuotaWorkflows() {}

    public static FilingQuotaService newFilingQuotaService(FilingQuotaStore store, Clock clock, Registry flags) {
        return new FilingQuotaService(
                store,
                FilingQuotaRules.defaultFilingQuotaValidator(),
                clock,
                new ArrayList<>(),
                FilingQuotaEngines.defaultFilingQuotaEngine(flags));
    }
}
