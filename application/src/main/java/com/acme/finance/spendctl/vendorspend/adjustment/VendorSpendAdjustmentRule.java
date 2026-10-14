package com.acme.finance.spendctl.vendorspend.adjustment;

import java.util.List;

/** A rule a vendor spend adjustment must pass. Check returns its problems, or none. */
public interface VendorSpendAdjustmentRule {
    List<String> check(VendorSpendAdjustment item);
}
