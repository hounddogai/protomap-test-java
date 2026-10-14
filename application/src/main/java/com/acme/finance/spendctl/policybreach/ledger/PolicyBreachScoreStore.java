package com.acme.finance.spendctl.policybreach.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps policy breach scores by code. */
public interface PolicyBreachScoreStore {
    Optional<PolicyBreachScore> find(String code);

    void save(PolicyBreachScore item);

    boolean remove(String code);

    List<PolicyBreachScore> list();
}
