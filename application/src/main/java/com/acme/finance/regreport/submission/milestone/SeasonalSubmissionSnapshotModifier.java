package com.acme.finance.regreport.submission.milestone;

/** One step of the seasonal submission snapshot calculation. */
public interface SeasonalSubmissionSnapshotModifier {
    String describe();

    double adjust(SeasonalSubmissionSnapshot item, double value);
}
