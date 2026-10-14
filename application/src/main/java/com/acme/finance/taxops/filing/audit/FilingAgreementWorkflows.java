package com.acme.finance.taxops.filing.audit;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FilingAgreementWorkflows {
    private FilingAgreementWorkflows() {}

    public static FilingAgreementCoordinator newFilingAgreementCoordinator(FilingAgreementStore store, Clock clock, Registry flags) {
        return new FilingAgreementCoordinator(
                store,
                FilingAgreementRules.defaultFilingAgreementValidator(),
                clock,
                new ArrayList<>(),
                FilingAgreementEngines.defaultFilingAgreementEngine(flags));
    }
}
