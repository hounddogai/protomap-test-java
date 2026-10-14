package com.acme.finance.fpna.scenario.recorditem;

import java.util.List;

/** A rule a scenario reservation must pass. Check returns its problems, or none. */
public interface ScenarioReservationRule {
    List<String> check(ScenarioReservation item);
}
