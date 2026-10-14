package com.acme.finance.fpna.scenario.mapping;

/** One step of the rolling scenario notice calculation. */
public interface RollingScenarioNoticeFactor {
    String describe();

    double adjust(RollingScenarioNotice item, double value);
}
