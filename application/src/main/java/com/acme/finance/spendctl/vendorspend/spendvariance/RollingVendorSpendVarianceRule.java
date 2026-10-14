package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.List;

/** A rule a rolling vendor spend variance must pass. Check returns its problems, or none. */
public interface RollingVendorSpendVarianceRule {
    List<String> check(RollingVendorSpendVariance item);
}
