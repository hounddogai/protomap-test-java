package com.acme.finance.regreport.template.policy;

public final class FallbackTemplateAllocations {
    private FallbackTemplateAllocations() {}

    /** Starts a fallback template allocation in status created. */
    public static FallbackTemplateAllocation newFallbackTemplateAllocation(String code, String name) {
        return new FallbackTemplateAllocation(
                code,
                name,
                "",
                0,
                "",
                false,
                "",
                FallbackTemplateAllocationStatus.CREATED);
    }
}
