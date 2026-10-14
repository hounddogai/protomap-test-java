package com.acme.finance.fpna.scenario.template;

import java.util.List;

/** A rule a scenario template must pass. Check returns its problems, or none. */
public interface ScenarioTemplateRule {
    List<String> check(ScenarioTemplate item);
}
