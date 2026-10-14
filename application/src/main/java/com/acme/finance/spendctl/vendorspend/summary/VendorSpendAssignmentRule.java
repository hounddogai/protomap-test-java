package com.acme.finance.spendctl.vendorspend.summary;

import java.util.List;

/** A rule a vendor spend assignment must pass. Check returns its problems, or none. */
public interface VendorSpendAssignmentRule {
    List<String> check(VendorSpendAssignment item);
}
