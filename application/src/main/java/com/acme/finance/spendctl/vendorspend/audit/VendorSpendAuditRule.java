package com.acme.finance.spendctl.vendorspend.audit;

import java.util.List;

/** A rule a vendor spend audit must pass. Check returns its problems, or none. */
public interface VendorSpendAuditRule {
    List<String> check(VendorSpendAudit item);
}
