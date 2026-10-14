package com.acme.finance.investor.fund.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps fund templates by code. */
public interface FundTemplateStore {
    Optional<FundTemplate> find(String code);

    void save(FundTemplate item);

    boolean remove(String code);

    List<FundTemplate> list();
}
