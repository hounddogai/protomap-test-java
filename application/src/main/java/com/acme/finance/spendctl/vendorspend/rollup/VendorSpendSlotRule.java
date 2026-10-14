package com.acme.finance.spendctl.vendorspend.rollup;

import java.util.List;

/** A rule a vendor spend slot must pass. Check returns its problems, or none. */
public interface VendorSpendSlotRule {
    List<String> check(VendorSpendSlot item);
}
