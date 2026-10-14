package com.acme.finance.fpna.headcountplan.template;

/** One step of the headcount plan template calculation. */
public interface HeadcountPlanTemplateAdjuster {
    String describe();

    double adjust(HeadcountPlanTemplate item, double value);
}
