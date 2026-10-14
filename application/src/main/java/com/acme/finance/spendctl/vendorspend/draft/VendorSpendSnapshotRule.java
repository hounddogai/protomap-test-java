package com.acme.finance.spendctl.vendorspend.draft;

import java.util.List;

/** A rule a vendor spend snapshot must pass. Check returns its problems, or none. */
public interface VendorSpendSnapshotRule {
    List<String> check(VendorSpendSnapshot item);
}
