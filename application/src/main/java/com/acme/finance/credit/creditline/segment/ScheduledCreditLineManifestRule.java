package com.acme.finance.credit.creditline.segment;

import java.util.List;

/** A rule a scheduled credit line manifest must pass. Check returns its problems, or none. */
public interface ScheduledCreditLineManifestRule {
    List<String> check(ScheduledCreditLineManifest item);
}
