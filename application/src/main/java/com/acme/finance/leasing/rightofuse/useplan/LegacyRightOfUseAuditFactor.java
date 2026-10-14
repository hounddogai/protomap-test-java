package com.acme.finance.leasing.rightofuse.useplan;

/** One step of the legacy right of use audit calculation. */
public interface LegacyRightOfUseAuditFactor {
    String describe();

    double adjust(LegacyRightOfUseAudit item, double value);
}
