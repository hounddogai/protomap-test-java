package com.acme.finance.credit.creditline.segment;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled credit line manifests by code. */
public interface ScheduledCreditLineManifestStore {
    Optional<ScheduledCreditLineManifest> find(String code);

    void save(ScheduledCreditLineManifest item);

    boolean remove(String code);

    List<ScheduledCreditLineManifest> list();
}
