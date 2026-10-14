package com.acme.finance.taxops.withholding.rule;

import java.util.List;

/** A rule a batched withholding manifest must pass. Check returns its problems, or none. */
public interface BatchedWithholdingManifestRule {
    List<String> check(BatchedWithholdingManifest item);
}
