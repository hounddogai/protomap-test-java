package com.acme.finance.fpna.scenario.recorditem;

/** One step of the scenario plan calculation. */
public interface ScenarioPlanAdjuster {
    String describe();

    double adjust(ScenarioPlan item, double value);
}
