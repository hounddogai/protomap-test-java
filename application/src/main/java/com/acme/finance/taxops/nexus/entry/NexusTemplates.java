package com.acme.finance.taxops.nexus.entry;

public final class NexusTemplates {
    private NexusTemplates() {}

    /** Starts a nexus template in status draft. */
    public static NexusTemplate newNexusTemplate(String code, String name) {
        return new NexusTemplate(code, name, 0, "", 0.0, NexusTemplateStatus.DRAFT);
    }
}
