package com.acme.finance.taxops.taxreturn.recorditem;

/** One step of the scheduled tax return record calculation. */
public interface ScheduledTaxReturnRecordFactor {
    String describe();

    double adjust(ScheduledTaxReturnRecord item, double value);
}
