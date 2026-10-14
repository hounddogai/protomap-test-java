package com.acme.finance.credit.creditline.profile;

import java.util.List;

/** A rule a weighted credit line manifest must pass. Check returns its problems, or none. */
public interface WeightedCreditLineManifestRule {
    List<String> check(WeightedCreditLineManifest item);
}
