package com.acme.finance.fpna.headcountplan.preference;

import java.util.List;

/** A rule a scheduled headcount plan manifest must pass. Check returns its problems, or none. */
public interface ScheduledHeadcountPlanManifestRule {
    List<String> check(ScheduledHeadcountPlanManifest item);
}
