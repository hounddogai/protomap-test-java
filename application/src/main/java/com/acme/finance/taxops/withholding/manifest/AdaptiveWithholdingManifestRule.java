package com.acme.finance.taxops.withholding.manifest;

import java.util.List;

/** A rule a adaptive withholding manifest must pass. Check returns its problems, or none. */
public interface AdaptiveWithholdingManifestRule {
    List<String> check(AdaptiveWithholdingManifest item);
}
