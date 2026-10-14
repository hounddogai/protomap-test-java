package com.acme.finance.regreport.submission.milestone;

/** One step of the submission template calculation. */
public interface SubmissionTemplateModifier {
    String describe();

    double adjust(SubmissionTemplate item, double value);
}
