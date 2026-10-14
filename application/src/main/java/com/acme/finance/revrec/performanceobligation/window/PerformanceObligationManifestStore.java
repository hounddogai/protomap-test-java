package com.acme.finance.revrec.performanceobligation.window;

import java.util.List;
import java.util.Optional;

/** Keeps performance obligation manifests by code. */
public interface PerformanceObligationManifestStore {
    Optional<PerformanceObligationManifest> find(String code);

    void save(PerformanceObligationManifest item);

    boolean remove(String code);

    List<PerformanceObligationManifest> list();
}
