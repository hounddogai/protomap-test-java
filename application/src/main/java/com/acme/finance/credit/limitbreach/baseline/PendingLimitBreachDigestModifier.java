package com.acme.finance.credit.limitbreach.baseline;

/** One step of the pending limit breach digest calculation. */
public interface PendingLimitBreachDigestModifier {
    String describe();

    double adjust(PendingLimitBreachDigest item, double value);
}
