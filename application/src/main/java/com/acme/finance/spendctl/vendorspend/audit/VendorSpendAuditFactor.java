package com.acme.finance.spendctl.vendorspend.audit;

/** One step of the vendor spend audit calculation. */
public interface VendorSpendAuditFactor {
    String describe();

    double adjust(VendorSpendAudit item, double value);
}
