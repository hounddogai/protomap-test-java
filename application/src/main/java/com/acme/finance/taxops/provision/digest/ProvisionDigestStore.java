package com.acme.finance.taxops.provision.digest;

import java.util.List;
import java.util.Optional;

/** Keeps provision digests by code. */
public interface ProvisionDigestStore {
    Optional<ProvisionDigest> find(String code);

    void save(ProvisionDigest item);

    boolean remove(String code);

    List<ProvisionDigest> list();
}
