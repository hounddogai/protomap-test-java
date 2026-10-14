package com.acme.finance.taxops.withholding.withholdingbundle;

import java.util.List;

/** A rule a withholding digest must pass. Check returns its problems, or none. */
public interface WithholdingDigestRule {
    List<String> check(WithholdingDigest item);
}
