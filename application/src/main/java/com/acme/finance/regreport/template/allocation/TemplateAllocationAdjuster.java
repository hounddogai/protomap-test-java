package com.acme.finance.regreport.template.allocation;

/** One step of the template allocation calculation. */
public interface TemplateAllocationAdjuster {
    String describe();

    double adjust(TemplateAllocation item, double value);
}
