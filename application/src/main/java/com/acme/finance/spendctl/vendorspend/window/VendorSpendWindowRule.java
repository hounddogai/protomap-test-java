package com.acme.finance.spendctl.vendorspend.window;

import java.util.List;

/** A rule a vendor spend window must pass. Check returns its problems, or none. */
public interface VendorSpendWindowRule {
    List<String> check(VendorSpendWindow item);
}
