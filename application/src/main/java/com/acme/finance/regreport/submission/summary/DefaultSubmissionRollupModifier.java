package com.acme.finance.regreport.submission.summary;

/** One step of the default submission rollup calculation. */
public interface DefaultSubmissionRollupModifier {
    String describe();

    double adjust(DefaultSubmissionRollup item, double value);
}
