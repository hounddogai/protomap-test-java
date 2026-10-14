package com.acme.finance.taxops.withholding.withholdingbundle;

import java.util.List;

/** A rule a capped withholding bundle must pass. Check returns its problems, or none. */
public interface CappedWithholdingBundleRule {
    List<String> check(CappedWithholdingBundle item);
}
