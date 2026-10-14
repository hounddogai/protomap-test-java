package com.acme.finance.taxops.withholding.rule;

import java.util.List;
import java.util.Optional;

/** Keeps withholding rules by code. */
public interface WithholdingRuleStore {
    Optional<WithholdingRule> find(String code);

    void save(WithholdingRule item);

    boolean remove(String code);

    List<WithholdingRule> list();
}
