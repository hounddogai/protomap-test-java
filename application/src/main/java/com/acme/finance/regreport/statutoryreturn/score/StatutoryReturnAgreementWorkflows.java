package com.acme.finance.regreport.statutoryreturn.score;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StatutoryReturnAgreementWorkflows {
    private StatutoryReturnAgreementWorkflows() {}

    public static StatutoryReturnAgreementCoordinator newStatutoryReturnAgreementCoordinator(StatutoryReturnAgreementStore store, Clock clock) {
        return new StatutoryReturnAgreementCoordinator(
                store,
                StatutoryReturnAgreementRules.defaultStatutoryReturnAgreementValidator(),
                clock,
                new ArrayList<>());
    }
}
