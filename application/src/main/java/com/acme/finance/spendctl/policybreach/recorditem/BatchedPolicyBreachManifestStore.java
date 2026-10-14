package com.acme.finance.spendctl.policybreach.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps batched policy breach manifests by code. */
public interface BatchedPolicyBreachManifestStore {
    Optional<BatchedPolicyBreachManifest> find(String code);

    void save(BatchedPolicyBreachManifest item);

    boolean remove(String code);

    List<BatchedPolicyBreachManifest> list();
}
