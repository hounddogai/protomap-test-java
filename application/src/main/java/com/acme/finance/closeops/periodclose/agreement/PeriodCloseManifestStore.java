package com.acme.finance.closeops.periodclose.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps period close manifests by code. */
public interface PeriodCloseManifestStore {
    Optional<PeriodCloseManifest> find(String code);

    void save(PeriodCloseManifest item);

    boolean remove(String code);

    List<PeriodCloseManifest> list();
}
