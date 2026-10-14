package com.acme.finance.regreport.template.policy;

import java.util.List;
import java.util.Optional;

/** Keeps fallback template allocations by code. */
public interface FallbackTemplateAllocationStore {
    Optional<FallbackTemplateAllocation> find(String code);

    void save(FallbackTemplateAllocation item);

    boolean remove(String code);

    List<FallbackTemplateAllocation> list();
}
