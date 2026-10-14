package com.acme.finance.taxops.withholding.baseline;

import java.util.List;

/** A rule a withholding mapping must pass. Check returns its problems, or none. */
public interface WithholdingMappingRule {
    List<String> check(WithholdingMapping item);
}
