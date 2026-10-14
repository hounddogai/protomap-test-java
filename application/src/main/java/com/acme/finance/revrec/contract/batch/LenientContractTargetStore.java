package com.acme.finance.revrec.contract.batch;

import java.util.List;
import java.util.Optional;

/** Keeps lenient contract targets by code. */
public interface LenientContractTargetStore {
    Optional<LenientContractTarget> find(String code);

    void save(LenientContractTarget item);

    boolean remove(String code);

    List<LenientContractTarget> list();
}
