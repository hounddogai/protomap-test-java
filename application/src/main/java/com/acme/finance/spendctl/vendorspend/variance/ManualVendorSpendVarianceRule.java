package com.acme.finance.spendctl.vendorspend.variance;

import java.util.List;

/** A rule a manual vendor spend variance must pass. Check returns its problems, or none. */
public interface ManualVendorSpendVarianceRule {
    List<String> check(ManualVendorSpendVariance item);
}
