package com.acme.finance.closeops.periodclose.digest;

import java.util.List;
import java.util.Optional;

/** Keeps period close digests by code. */
public interface PeriodCloseDigestStore {
    Optional<PeriodCloseDigest> find(String code);

    void save(PeriodCloseDigest item);

    boolean remove(String code);

    List<PeriodCloseDigest> list();
}
