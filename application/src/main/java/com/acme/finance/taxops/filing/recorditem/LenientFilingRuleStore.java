package com.acme.finance.taxops.filing.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps lenient filing rules by code. */
public interface LenientFilingRuleStore {
    Optional<LenientFilingRule> find(String code);

    void save(LenientFilingRule item);

    boolean remove(String code);

    List<LenientFilingRule> list();
}
