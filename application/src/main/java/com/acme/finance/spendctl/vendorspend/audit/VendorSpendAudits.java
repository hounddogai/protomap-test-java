package com.acme.finance.spendctl.vendorspend.audit;

public final class VendorSpendAudits {
    private VendorSpendAudits() {}

    /** Starts a vendor spend audit in status proposed. */
    public static VendorSpendAudit newVendorSpendAudit(String code, String name) {
        return new VendorSpendAudit(code, name, "", 0.0, "", 0, "", 0, VendorSpendAuditStatus.PROPOSED);
    }
}
