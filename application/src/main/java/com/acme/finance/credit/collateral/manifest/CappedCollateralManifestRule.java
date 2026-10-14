package com.acme.finance.credit.collateral.manifest;

import java.util.List;

/** A rule a capped collateral manifest must pass. Check returns its problems, or none. */
public interface CappedCollateralManifestRule {
    List<String> check(CappedCollateralManifest item);
}
