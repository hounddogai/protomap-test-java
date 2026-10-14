package com.acme.finance.regreport.submission.cycle;

/** One step of the regional submission tier calculation. */
public interface RegionalSubmissionTierModifier {
    String describe();

    double adjust(RegionalSubmissionTier item, double value);
}
