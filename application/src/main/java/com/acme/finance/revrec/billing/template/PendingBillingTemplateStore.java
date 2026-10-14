package com.acme.finance.revrec.billing.template;

import java.util.List;
import java.util.Optional;

/** Keeps pending billing templates by code. */
public interface PendingBillingTemplateStore {
    Optional<PendingBillingTemplate> find(String code);

    void save(PendingBillingTemplate item);

    boolean remove(String code);

    List<PendingBillingTemplate> list();
}
