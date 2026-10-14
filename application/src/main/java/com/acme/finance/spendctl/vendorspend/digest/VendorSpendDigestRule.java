package com.acme.finance.spendctl.vendorspend.digest;

import java.util.List;

/** A rule a vendor spend digest must pass. Check returns its problems, or none. */
public interface VendorSpendDigestRule {
    List<String> check(VendorSpendDigest item);
}
