package com.acme.finance.taxops.withholding.review;

import java.util.List;

/** A rule a withholding window must pass. Check returns its problems, or none. */
public interface WithholdingWindowRule {
    List<String> check(WithholdingWindow item);
}
