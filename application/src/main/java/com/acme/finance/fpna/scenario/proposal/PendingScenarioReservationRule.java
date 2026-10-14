package com.acme.finance.fpna.scenario.proposal;

import java.util.List;

/** A rule a pending scenario reservation must pass. Check returns its problems, or none. */
public interface PendingScenarioReservationRule {
    List<String> check(PendingScenarioReservation item);
}
