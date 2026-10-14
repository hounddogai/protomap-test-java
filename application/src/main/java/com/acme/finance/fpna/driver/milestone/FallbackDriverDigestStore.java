package com.acme.finance.fpna.driver.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps fallback driver digests by code. */
public interface FallbackDriverDigestStore {
    Optional<FallbackDriverDigest> find(String code);

    void save(FallbackDriverDigest item);

    boolean remove(String code);

    List<FallbackDriverDigest> list();
}
