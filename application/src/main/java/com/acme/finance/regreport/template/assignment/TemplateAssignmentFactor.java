package com.acme.finance.regreport.template.assignment;

/** One step of the template assignment calculation. */
public interface TemplateAssignmentFactor {
    String describe();

    double adjust(TemplateAssignment item, double value);
}
