package com.acme.finance.credit.exposure.snapshot;

import java.util.List;

/** A rule a exposure plan must pass. Check returns its problems, or none. */
public interface ExposurePlanRule {
    List<String> check(ExposurePlan item);
}
