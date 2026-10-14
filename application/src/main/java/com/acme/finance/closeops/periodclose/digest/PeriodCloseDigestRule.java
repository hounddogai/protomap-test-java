package com.acme.finance.closeops.periodclose.digest;

import java.util.List;

/** A rule a period close digest must pass. Check returns its problems, or none. */
public interface PeriodCloseDigestRule {
    List<String> check(PeriodCloseDigest item);
}
