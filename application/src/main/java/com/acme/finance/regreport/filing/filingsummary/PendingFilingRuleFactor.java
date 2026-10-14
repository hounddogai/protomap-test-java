package com.acme.finance.regreport.filing.filingsummary;

/** One step of the pending filing rule calculation. */
public interface PendingFilingRuleFactor {
    String describe();

    double adjust(PendingFilingRule item, double value);
}
