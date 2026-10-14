package com.acme.finance.cashmgmt.cashposition.positionquota;

import java.util.List;

/** A rule a tiered cash position manifest must pass. Check returns its problems, or none. */
public interface TieredCashPositionManifestRule {
    List<String> check(TieredCashPositionManifest item);
}
