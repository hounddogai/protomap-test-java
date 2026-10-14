package com.acme.finance.revrec.contract.review;

import java.util.List;
import java.util.Optional;

/** Keeps lenient contract groups by code. */
public interface LenientContractGroupStore {
    Optional<LenientContractGroup> find(String code);

    void save(LenientContractGroup item);

    boolean remove(String code);

    List<LenientContractGroup> list();
}
