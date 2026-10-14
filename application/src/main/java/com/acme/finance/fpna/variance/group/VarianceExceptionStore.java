package com.acme.finance.fpna.variance.group;

import java.util.List;
import java.util.Optional;

/** Keeps variance exceptions by code. */
public interface VarianceExceptionStore {
    Optional<VarianceException> find(String code);

    void save(VarianceException item);

    boolean remove(String code);

    List<VarianceException> list();
}
