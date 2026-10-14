package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

/** One step of the rolling statutory return audit calculation. */
public interface RollingStatutoryReturnAuditAdjuster {
    String describe();

    double adjust(RollingStatutoryReturnAudit item, double value);
}
