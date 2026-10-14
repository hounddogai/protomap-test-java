package com.acme.finance.fpna.variance.request;

import java.util.List;
import java.util.Optional;

/** Keeps variance requests by code. */
public interface VarianceRequestStore {
    Optional<VarianceRequest> find(String code);

    void save(VarianceRequest item);

    boolean remove(String code);

    List<VarianceRequest> list();
}
