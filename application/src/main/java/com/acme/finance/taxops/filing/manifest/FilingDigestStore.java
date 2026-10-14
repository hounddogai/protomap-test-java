package com.acme.finance.taxops.filing.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps filing digests by code. */
public interface FilingDigestStore {
    Optional<FilingDigest> find(String code);

    void save(FilingDigest item);

    boolean remove(String code);

    List<FilingDigest> list();
}
