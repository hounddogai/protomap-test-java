package com.acme.finance.fpna.variance.variancegroup;

import java.util.List;
import java.util.Optional;

/** Keeps primary variance groups by code. */
public interface PrimaryVarianceGroupStore {
    Optional<PrimaryVarianceGroup> find(String code);

    void save(PrimaryVarianceGroup item);

    boolean remove(String code);

    List<PrimaryVarianceGroup> list();
}
