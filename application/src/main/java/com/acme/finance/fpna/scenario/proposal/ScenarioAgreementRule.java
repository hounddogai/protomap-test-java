package com.acme.finance.fpna.scenario.proposal;

import java.util.List;

/** A rule a scenario agreement must pass. Check returns its problems, or none. */
public interface ScenarioAgreementRule {
    List<String> check(ScenarioAgreement item);
}
