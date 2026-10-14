package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DefaultCommitmentForecastWorkflows {
    private DefaultCommitmentForecastWorkflows() {}

    public static DefaultCommitmentForecastCoordinator newDefaultCommitmentForecastCoordinator(DefaultCommitmentForecastStore store, Clock clock) {
        return new DefaultCommitmentForecastCoordinator(
                store,
                DefaultCommitmentForecastRules.defaultDefaultCommitmentForecastValidator(),
                clock,
                new ArrayList<>());
    }
}
