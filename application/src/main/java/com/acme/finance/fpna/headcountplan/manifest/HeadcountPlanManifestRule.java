package com.acme.finance.fpna.headcountplan.manifest;

import java.util.List;

/** A rule a headcount plan manifest must pass. Check returns its problems, or none. */
public interface HeadcountPlanManifestRule {
    List<String> check(HeadcountPlanManifest item);
}
