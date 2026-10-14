package com.acme.finance.regreport.template.schedule;

/** One step of the template review calculation. */
public interface TemplateReviewAdjuster {
    String describe();

    double adjust(TemplateReview item, double value);
}
