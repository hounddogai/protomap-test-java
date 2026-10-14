package com.acme.finance.spendctl.vendorspend.request;

import java.util.List;

/** A rule a vendor spend request must pass. Check returns its problems, or none. */
public interface VendorSpendRequestRule {
    List<String> check(VendorSpendRequest item);
}
