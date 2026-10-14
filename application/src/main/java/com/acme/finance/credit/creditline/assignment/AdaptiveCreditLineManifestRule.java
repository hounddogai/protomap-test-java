package com.acme.finance.credit.creditline.assignment;

import java.util.List;

/** A rule a adaptive credit line manifest must pass. Check returns its problems, or none. */
public interface AdaptiveCreditLineManifestRule {
    List<String> check(AdaptiveCreditLineManifest item);
}
