package com.acme.finance.regreport.submission.tier;

/** One step of the pending submission tier calculation. */
public interface PendingSubmissionTierModifier {
    String describe();

    double adjust(PendingSubmissionTier item, double value);
}
