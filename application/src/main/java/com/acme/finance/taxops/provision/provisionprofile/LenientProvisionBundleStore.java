package com.acme.finance.taxops.provision.provisionprofile;

import java.util.List;
import java.util.Optional;

/** Keeps lenient provision bundles by code. */
public interface LenientProvisionBundleStore {
    Optional<LenientProvisionBundle> find(String code);

    void save(LenientProvisionBundle item);

    boolean remove(String code);

    List<LenientProvisionBundle> list();
}
