package com.acme.finance.regreport.template.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps template allocations by code. */
public interface TemplateAllocationStore {
    Optional<TemplateAllocation> find(String code);

    void save(TemplateAllocation item);

    boolean remove(String code);

    List<TemplateAllocation> list();
}
