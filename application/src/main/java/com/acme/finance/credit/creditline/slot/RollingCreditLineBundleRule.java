package com.acme.finance.credit.creditline.slot;

import java.util.List;

/** A rule a rolling credit line bundle must pass. Check returns its problems, or none. */
public interface RollingCreditLineBundleRule {
    List<String> check(RollingCreditLineBundle item);
}
