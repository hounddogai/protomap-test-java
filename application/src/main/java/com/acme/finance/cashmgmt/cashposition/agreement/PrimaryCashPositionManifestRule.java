package com.acme.finance.cashmgmt.cashposition.agreement;

import java.util.List;

/** A rule a primary cash position manifest must pass. Check returns its problems, or none. */
public interface PrimaryCashPositionManifestRule {
    List<String> check(PrimaryCashPositionManifest item);
}
