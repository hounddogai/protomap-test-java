package com.acme.finance.credit.creditline.score;

import java.util.List;

/** A rule a credit line manifest must pass. Check returns its problems, or none. */
public interface CreditLineManifestRule {
    List<String> check(CreditLineManifest item);
}
