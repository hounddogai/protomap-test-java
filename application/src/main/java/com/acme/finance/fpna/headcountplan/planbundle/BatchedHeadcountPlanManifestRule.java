package com.acme.finance.fpna.headcountplan.planbundle;

import java.util.List;

/** A rule a batched headcount plan manifest must pass. Check returns its problems, or none. */
public interface BatchedHeadcountPlanManifestRule {
    List<String> check(BatchedHeadcountPlanManifest item);
}
