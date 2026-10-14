package com.acme.finance.investor.distribution.distributionsnapshot;

import java.util.List;

/** A rule a lenient distribution manifest must pass. Check returns its problems, or none. */
public interface LenientDistributionManifestRule {
    List<String> check(LenientDistributionManifest item);
}
