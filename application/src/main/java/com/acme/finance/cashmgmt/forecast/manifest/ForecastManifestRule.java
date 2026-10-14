package com.acme.finance.cashmgmt.forecast.manifest;

import java.util.List;

/** A rule a forecast manifest must pass. Check returns its problems, or none. */
public interface ForecastManifestRule {
    List<String> check(ForecastManifest item);
}
