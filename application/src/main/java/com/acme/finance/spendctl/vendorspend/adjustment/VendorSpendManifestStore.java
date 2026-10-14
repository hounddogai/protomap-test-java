package com.acme.finance.spendctl.vendorspend.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps vendor spend manifests by code. */
public interface VendorSpendManifestStore {
    Optional<VendorSpendManifest> find(String code);

    void save(VendorSpendManifest item);

    boolean remove(String code);

    List<VendorSpendManifest> list();
}
