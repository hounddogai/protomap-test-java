package com.acme.finance.credit.creditline.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps credit line rules by code. */
public interface CreditLineRuleStore {
    Optional<CreditLineRule> find(String code);

    void save(CreditLineRule item);

    boolean remove(String code);

    List<CreditLineRule> list();
}
