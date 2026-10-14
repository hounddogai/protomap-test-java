package com.acme.finance.spendctl.policybreach.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps policy breach manifests by code. */
public interface PolicyBreachManifestStore {
    Optional<PolicyBreachManifest> find(String code);

    void save(PolicyBreachManifest item);

    boolean remove(String code);

    List<PolicyBreachManifest> list();
}
