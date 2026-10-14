package com.acme.finance.regreport.template.schedule;

/** One step of the template schedule calculation. */
public interface TemplateScheduleFactor {
    String describe();

    double adjust(TemplateSchedule item, double value);
}
