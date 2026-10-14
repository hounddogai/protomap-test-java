package com.acme.finance.credit.exposure.segment;

import java.util.List;

/** A rule a regional exposure manifest must pass. Check returns its problems, or none. */
public interface RegionalExposureManifestRule {
    List<String> check(RegionalExposureManifest item);
}
