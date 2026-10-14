package com.acme.finance.taxops.withholding.review;

import java.util.List;
import java.util.Optional;

/** Keeps global withholding digests by code. */
public interface GlobalWithholdingDigestStore {
    Optional<GlobalWithholdingDigest> find(String code);

    void save(GlobalWithholdingDigest item);

    boolean remove(String code);

    List<GlobalWithholdingDigest> list();
}
