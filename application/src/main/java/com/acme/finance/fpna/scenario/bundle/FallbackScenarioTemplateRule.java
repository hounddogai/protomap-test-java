package com.acme.finance.fpna.scenario.bundle;

import java.util.List;

/** A rule a fallback scenario template must pass. Check returns its problems, or none. */
public interface FallbackScenarioTemplateRule {
    List<String> check(FallbackScenarioTemplate item);
}
