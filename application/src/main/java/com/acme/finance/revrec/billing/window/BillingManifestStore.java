package com.acme.finance.revrec.billing.window;

import java.util.List;
import java.util.Optional;

/** Keeps billing manifests by code. */
public interface BillingManifestStore {
    Optional<BillingManifest> find(String code);

    void save(BillingManifest item);

    boolean remove(String code);

    List<BillingManifest> list();
}
