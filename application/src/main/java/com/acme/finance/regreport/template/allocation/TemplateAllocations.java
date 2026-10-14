package com.acme.finance.regreport.template.allocation;

public final class TemplateAllocations {
    private TemplateAllocations() {}

    /** Starts a template allocation in status draft. */
    public static TemplateAllocation newTemplateAllocation(String code, String title) {
        return new TemplateAllocation(code, title, 0, 0, 0, 0, 0.0, 0.0, 0, TemplateAllocationStatus.DRAFT);
    }
}
