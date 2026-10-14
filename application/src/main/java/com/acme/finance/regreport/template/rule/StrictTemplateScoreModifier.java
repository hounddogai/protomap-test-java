package com.acme.finance.regreport.template.rule;

/** One step of the strict template score calculation. */
public interface StrictTemplateScoreModifier {
    String describe();

    double adjust(StrictTemplateScore item, double value);
}
