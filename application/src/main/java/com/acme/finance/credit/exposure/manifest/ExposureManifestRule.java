package com.acme.finance.credit.exposure.manifest;

import java.util.List;

/** A rule a exposure manifest must pass. Check returns its problems, or none. */
public interface ExposureManifestRule {
    List<String> check(ExposureManifest item);
}
