package com.acme.finance.regreport.statutoryreturn.score;

import java.util.List;
import java.util.Optional;

/** Keeps primary statutory return variances by code. */
public interface PrimaryStatutoryReturnVarianceStore {
    Optional<PrimaryStatutoryReturnVariance> find(String code);

    void save(PrimaryStatutoryReturnVariance item);

    boolean remove(String code);

    List<PrimaryStatutoryReturnVariance> list();
}
