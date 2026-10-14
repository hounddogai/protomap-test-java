package com.acme.finance.regreport.template.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive template slots by code. */
public interface AdaptiveTemplateSlotStore {
    Optional<AdaptiveTemplateSlot> find(String code);

    void save(AdaptiveTemplateSlot item);

    boolean remove(String code);

    List<AdaptiveTemplateSlot> list();
}
