package com.acme.finance.fpna.headcountplan.tier;

import java.util.List;

/** A rule a regional headcount plan manifest must pass. Check returns its problems, or none. */
public interface RegionalHeadcountPlanManifestRule {
    List<String> check(RegionalHeadcountPlanManifest item);
}
