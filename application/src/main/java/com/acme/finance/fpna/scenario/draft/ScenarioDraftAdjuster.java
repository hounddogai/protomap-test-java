package com.acme.finance.fpna.scenario.draft;

/** One step of the scenario draft calculation. */
public interface ScenarioDraftAdjuster {
    String describe();

    double adjust(ScenarioDraft item, double value);
}
