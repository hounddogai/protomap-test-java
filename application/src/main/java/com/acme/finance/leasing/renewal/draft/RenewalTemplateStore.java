package com.acme.finance.leasing.renewal.draft;

import java.util.List;
import java.util.Optional;

/** Keeps renewal templates by code. */
public interface RenewalTemplateStore {
    Optional<RenewalTemplate> find(String code);

    void save(RenewalTemplate item);

    boolean remove(String code);

    List<RenewalTemplate> list();
}
