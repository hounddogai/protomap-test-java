package com.acme.finance.regreport.statutoryreturn.group;

/** One step of the statutory return audit calculation. */
public interface StatutoryReturnAuditFactor {
    String describe();

    double adjust(StatutoryReturnAudit item, double value);
}
