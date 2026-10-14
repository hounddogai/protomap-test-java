package com.acme.finance.credit.creditline.audit;

import java.util.List;
import java.util.Optional;

/** Keeps global credit line targets by code. */
public interface GlobalCreditLineTargetStore {
    Optional<GlobalCreditLineTarget> find(String code);

    void save(GlobalCreditLineTarget item);

    boolean remove(String code);

    List<GlobalCreditLineTarget> list();
}
