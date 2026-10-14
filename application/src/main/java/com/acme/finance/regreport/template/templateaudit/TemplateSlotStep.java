package com.acme.finance.regreport.template.templateaudit;

/** One step of the template slot calculation. */
public interface TemplateSlotStep {
    String describe();

    double adjust(TemplateSlot item, double value);
}
