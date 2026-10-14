package com.acme.finance.regreport.template.estimate;

/** One step of the template target calculation. */
public interface TemplateTargetModifier {
    String describe();

    double adjust(TemplateTarget item, double value);
}
