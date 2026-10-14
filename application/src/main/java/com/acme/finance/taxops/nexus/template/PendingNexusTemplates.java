package com.acme.finance.taxops.nexus.template;

public final class PendingNexusTemplates {
    private PendingNexusTemplates() {}

    /** Starts a pending nexus template in status created. */
    public static PendingNexusTemplate newPendingNexusTemplate(String code, String label) {
        return new PendingNexusTemplate(code, label, 0.0, 0, 0.0, 0, 0.0, PendingNexusTemplateStatus.CREATED);
    }
}
