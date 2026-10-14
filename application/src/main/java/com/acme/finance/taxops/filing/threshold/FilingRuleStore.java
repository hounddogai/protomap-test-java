package com.acme.finance.taxops.filing.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps filing rules by code. */
public interface FilingRuleStore {
    Optional<FilingRule> find(String code);

    void save(FilingRule item);

    boolean remove(String code);

    List<FilingRule> list();
}
