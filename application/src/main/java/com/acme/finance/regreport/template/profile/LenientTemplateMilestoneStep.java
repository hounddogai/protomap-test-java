package com.acme.finance.regreport.template.profile;

/** One step of the lenient template milestone calculation. */
public interface LenientTemplateMilestoneStep {
    String describe();

    double adjust(LenientTemplateMilestone item, double value);
}
