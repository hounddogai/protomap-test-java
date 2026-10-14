package com.acme.finance.investor.nav.template;

import java.util.List;
import java.util.Optional;

/** Keeps nav drafts by code. */
public interface NavDraftStore {
    Optional<NavDraft> find(String code);

    void save(NavDraft item);

    boolean remove(String code);

    List<NavDraft> list();
}
