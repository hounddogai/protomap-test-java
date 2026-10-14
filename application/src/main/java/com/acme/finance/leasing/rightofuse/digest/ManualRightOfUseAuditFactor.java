package com.acme.finance.leasing.rightofuse.digest;

/** One step of the manual right of use audit calculation. */
public interface ManualRightOfUseAuditFactor {
    String describe();

    double adjust(ManualRightOfUseAudit item, double value);
}
