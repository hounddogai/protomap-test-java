package com.acme.finance.cashmgmt.forecast.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps forecast manifests by code. */
public interface ForecastManifestStore {
    Optional<ForecastManifest> find(String code);

    void save(ForecastManifest item);

    boolean remove(String code);

    List<ForecastManifest> list();
}
