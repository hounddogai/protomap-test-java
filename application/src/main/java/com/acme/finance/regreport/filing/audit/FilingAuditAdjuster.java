package com.acme.finance.regreport.filing.audit;

/** One step of the filing audit calculation. */
public interface FilingAuditAdjuster {
    String describe();

    double adjust(FilingAudit item, double value);
}
