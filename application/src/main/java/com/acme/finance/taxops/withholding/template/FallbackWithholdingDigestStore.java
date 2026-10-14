package com.acme.finance.taxops.withholding.template;

import java.util.List;
import java.util.Optional;

/** Keeps fallback withholding digests by code. */
public interface FallbackWithholdingDigestStore {
    Optional<FallbackWithholdingDigest> find(String code);

    void save(FallbackWithholdingDigest item);

    boolean remove(String code);

    List<FallbackWithholdingDigest> list();
}
