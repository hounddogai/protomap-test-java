package com.acme.finance.regreport.template.audit;

/** One step of the template score calculation. */
public interface TemplateScoreAdjuster {
    String describe();

    double adjust(TemplateScore item, double value);
}
