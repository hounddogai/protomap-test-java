package com.acme.finance.credit.exposure.audit;

/** One step of the exposure audit calculation. */
public interface ExposureAuditStep {
    String describe();

    double adjust(ExposureAudit item, double value);
}
