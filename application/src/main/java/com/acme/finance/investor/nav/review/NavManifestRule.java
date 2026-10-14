package com.acme.finance.investor.nav.review;

import java.util.List;

/** A rule a nav manifest must pass. Check returns its problems, or none. */
public interface NavManifestRule {
    List<String> check(NavManifest item);
}
