package com.acme.finance.spendctl.vendorspend.ledger;

import java.util.List;

/** A rule a vendor spend allocation must pass. Check returns its problems, or none. */
public interface VendorSpendAllocationRule {
    List<String> check(VendorSpendAllocation item);
}
