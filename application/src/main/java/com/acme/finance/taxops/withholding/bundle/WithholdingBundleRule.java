package com.acme.finance.taxops.withholding.bundle;

import java.util.List;

/** A rule a withholding bundle must pass. Check returns its problems, or none. */
public interface WithholdingBundleRule {
    List<String> check(WithholdingBundle item);
}
