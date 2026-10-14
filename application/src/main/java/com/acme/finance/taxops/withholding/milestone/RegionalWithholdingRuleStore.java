package com.acme.finance.taxops.withholding.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps regional withholding rules by code. */
public interface RegionalWithholdingRuleStore {
    Optional<RegionalWithholdingRule> find(String code);

    void save(RegionalWithholdingRule item);

    boolean remove(String code);

    List<RegionalWithholdingRule> list();
}
