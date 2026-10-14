package com.acme.finance.investor.nav.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps fallback nav templates by code. */
public interface FallbackNavTemplateStore {
    Optional<FallbackNavTemplate> find(String code);

    void save(FallbackNavTemplate item);

    boolean remove(String code);

    List<FallbackNavTemplate> list();
}
