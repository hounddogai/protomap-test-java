package com.acme.finance.leasing.rightofuse.preference;

import java.util.List;
import java.util.Optional;

/** Keeps primary right of use manifests by code. */
public interface PrimaryRightOfUseManifestStore {
    Optional<PrimaryRightOfUseManifest> find(String code);

    void save(PrimaryRightOfUseManifest item);

    boolean remove(String code);

    List<PrimaryRightOfUseManifest> list();
}
