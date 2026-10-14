package com.acme.finance.fpna.variance.profile;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive variance profiles by code. */
public interface AdaptiveVarianceProfileStore {
    Optional<AdaptiveVarianceProfile> find(String code);

    void save(AdaptiveVarianceProfile item);

    boolean remove(String code);

    List<AdaptiveVarianceProfile> list();
}
