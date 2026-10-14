package com.acme.finance.taxops.withholding.withholdingreview;

import java.util.List;
import java.util.Optional;

/** Keeps withholding cycles by code. */
public interface WithholdingCycleStore {
    Optional<WithholdingCycle> find(String code);

    void save(WithholdingCycle item);

    boolean remove(String code);

    List<WithholdingCycle> list();
}
