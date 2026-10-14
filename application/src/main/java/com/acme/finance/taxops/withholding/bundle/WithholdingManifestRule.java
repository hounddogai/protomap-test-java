package com.acme.finance.taxops.withholding.bundle;

import java.util.List;

/** A rule a withholding manifest must pass. Check returns its problems, or none. */
public interface WithholdingManifestRule {
    List<String> check(WithholdingManifest item);
}
