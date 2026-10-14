package com.acme.finance.credit.collateral.assignment;

import java.util.List;

/** A rule a collateral manifest must pass. Check returns its problems, or none. */
public interface CollateralManifestRule {
    List<String> check(CollateralManifest item);
}
