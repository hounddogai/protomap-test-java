package com.acme.finance.investor.nav.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps nav templates by code. */
public interface NavTemplateStore {
    Optional<NavTemplate> find(String code);

    void save(NavTemplate item);

    boolean remove(String code);

    List<NavTemplate> list();
}
