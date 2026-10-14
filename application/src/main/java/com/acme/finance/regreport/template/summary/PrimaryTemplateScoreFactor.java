package com.acme.finance.regreport.template.summary;

/** One step of the primary template score calculation. */
public interface PrimaryTemplateScoreFactor {
    String describe();

    double adjust(PrimaryTemplateScore item, double value);
}
