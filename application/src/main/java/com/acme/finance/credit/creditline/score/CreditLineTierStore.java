package com.acme.finance.credit.creditline.score;

import java.util.List;
import java.util.Optional;

/** Keeps credit line tiers by code. */
public interface CreditLineTierStore {
    Optional<CreditLineTier> find(String code);

    void save(CreditLineTier item);

    boolean remove(String code);

    List<CreditLineTier> list();
}
