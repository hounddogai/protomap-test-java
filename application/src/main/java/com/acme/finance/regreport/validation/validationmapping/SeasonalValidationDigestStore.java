package com.acme.finance.regreport.validation.validationmapping;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal validation digests by code. */
public interface SeasonalValidationDigestStore {
    Optional<SeasonalValidationDigest> find(String code);

    void save(SeasonalValidationDigest item);

    boolean remove(String code);

    List<SeasonalValidationDigest> list();
}
