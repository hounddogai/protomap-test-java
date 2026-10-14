package com.acme.finance.taxops.withholding.withholdingrule;

import java.util.List;
import java.util.Optional;

/** Keeps tiered withholding rules by code. */
public interface TieredWithholdingRuleStore {
    Optional<TieredWithholdingRule> find(String code);

    void save(TieredWithholdingRule item);

    boolean remove(String code);

    List<TieredWithholdingRule> list();
}
