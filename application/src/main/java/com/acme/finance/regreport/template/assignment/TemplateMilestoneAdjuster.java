package com.acme.finance.regreport.template.assignment;

/** One step of the template milestone calculation. */
public interface TemplateMilestoneAdjuster {
    String describe();

    double adjust(TemplateMilestone item, double value);
}
