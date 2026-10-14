package com.acme.finance.spendctl.vendorspend.digest;

import java.util.List;

/** A rule a batched vendor spend override must pass. Check returns its problems, or none. */
public interface BatchedVendorSpendOverrideRule {
    List<String> check(BatchedVendorSpendOverride item);
}
