package com.acme.finance.fpna.variance.profile;

import java.util.List;
import java.util.Optional;

/** Keeps legacy variance profiles by code. */
public interface LegacyVarianceProfileStore {
    Optional<LegacyVarianceProfile> find(String code);

    void save(LegacyVarianceProfile item);

    boolean remove(String code);

    List<LegacyVarianceProfile> list();
}
