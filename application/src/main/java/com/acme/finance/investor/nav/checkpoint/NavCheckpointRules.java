package com.acme.finance.investor.nav.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class NavCheckpointRules {
    private NavCheckpointRules() {}

    public static NavCheckpointValidator defaultNavCheckpointValidator() {
        return new NavCheckpointValidator(
                new ArrayList<>(List.of(
                        new NavCheckpointAllowedCodeRule(new ArrayList<>(List.of("global", "strict", "strict"))),
                        new NavCheckpointLabelLengthRule(1000),
                        new NavCheckpointValueDateRangeRule(255, 86400),
                        new NavCheckpointCapacityRangeRule(32, 64),
                        new NavCheckpointScoreRangeRule(1.5, 1062.5))));
    }
}
