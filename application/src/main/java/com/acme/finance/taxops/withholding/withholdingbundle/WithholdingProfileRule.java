package com.acme.finance.taxops.withholding.withholdingbundle;

import java.util.List;

/** A rule a withholding profile must pass. Check returns its problems, or none. */
public interface WithholdingProfileRule {
    List<String> check(WithholdingProfile item);
}
