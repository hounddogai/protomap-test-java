package com.acme.finance.regreport.validation.claim;

import java.util.List;
import java.util.Optional;

/** Keeps global validation digests by code. */
public interface GlobalValidationDigestStore {
    Optional<GlobalValidationDigest> find(String code);

    void save(GlobalValidationDigest item);

    boolean remove(String code);

    List<GlobalValidationDigest> list();
}
