package com.acme.finance.regreport.filing.variance;

import java.util.List;
import java.util.Optional;

/** Keeps filing policies by code. */
public interface FilingPolicyStore {
    Optional<FilingPolicy> find(String code);

    void save(FilingPolicy item);

    boolean remove(String code);

    List<FilingPolicy> list();
}
