package com.acme.finance.leasing.rightofuse.manifest;

/** One step of the right of use audit calculation. */
public interface RightOfUseAuditModifier {
    String describe();

    double adjust(RightOfUseAudit item, double value);
}
