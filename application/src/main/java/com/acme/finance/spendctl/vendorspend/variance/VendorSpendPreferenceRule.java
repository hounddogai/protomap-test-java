package com.acme.finance.spendctl.vendorspend.variance;

import java.util.List;

/** A rule a vendor spend preference must pass. Check returns its problems, or none. */
public interface VendorSpendPreferenceRule {
    List<String> check(VendorSpendPreference item);
}
