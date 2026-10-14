package com.acme.finance.regreport.validation.digest;

import java.util.List;
import java.util.Optional;

/** Keeps legacy validation digests by code. */
public interface LegacyValidationDigestStore {
    Optional<LegacyValidationDigest> find(String code);

    void save(LegacyValidationDigest item);

    boolean remove(String code);

    List<LegacyValidationDigest> list();
}
