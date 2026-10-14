package com.acme.finance.spendctl.vendorspend.exception;

import java.util.List;

/** A rule a vendor spend policy must pass. Check returns its problems, or none. */
public interface VendorSpendPolicyRule {
    List<String> check(VendorSpendPolicy item);
}
