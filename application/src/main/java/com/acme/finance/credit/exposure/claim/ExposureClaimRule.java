package com.acme.finance.credit.exposure.claim;

import java.util.List;

/** A rule a exposure claim must pass. Check returns its problems, or none. */
public interface ExposureClaimRule {
    List<String> check(ExposureClaim item);
}
