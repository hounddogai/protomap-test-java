package com.acme.finance.fpna.headcountplan.planledger;

/** One step of the headcount plan forecast calculation. */
public interface HeadcountPlanForecastModifier {
    String describe();

    double adjust(HeadcountPlanForecast item, double value);
}
