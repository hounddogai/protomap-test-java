package com.acme.finance.taxops.filing.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal filing manifests by code. */
public interface SeasonalFilingManifestStore {
    Optional<SeasonalFilingManifest> find(String code);

    void save(SeasonalFilingManifest item);

    boolean remove(String code);

    List<SeasonalFilingManifest> list();
}
