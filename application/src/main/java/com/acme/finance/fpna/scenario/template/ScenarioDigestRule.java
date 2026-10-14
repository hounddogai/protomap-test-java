package com.acme.finance.fpna.scenario.template;

import java.util.List;

/** A rule a scenario digest must pass. Check returns its problems, or none. */
public interface ScenarioDigestRule {
    List<String> check(ScenarioDigest item);
}
