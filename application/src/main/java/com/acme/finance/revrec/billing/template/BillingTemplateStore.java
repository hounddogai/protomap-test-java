package com.acme.finance.revrec.billing.template;

import java.util.List;
import java.util.Optional;

/** Keeps billing templates by code. */
public interface BillingTemplateStore {
    Optional<BillingTemplate> find(String code);

    void save(BillingTemplate item);

    boolean remove(String code);

    List<BillingTemplate> list();
}
