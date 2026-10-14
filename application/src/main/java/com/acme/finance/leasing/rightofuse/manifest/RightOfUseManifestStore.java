package com.acme.finance.leasing.rightofuse.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps right of use manifests by code. */
public interface RightOfUseManifestStore {
    Optional<RightOfUseManifest> find(String code);

    void save(RightOfUseManifest item);

    boolean remove(String code);

    List<RightOfUseManifest> list();
}
