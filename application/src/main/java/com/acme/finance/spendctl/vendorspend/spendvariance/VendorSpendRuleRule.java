package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.List;

/** A rule a vendor spend rule must pass. Check returns its problems, or none. */
public interface VendorSpendRuleRule {
    List<String> check(VendorSpendRule item);
}
