package com.acme.finance.taxops.nexus.template;

/** One step of the pending nexus template calculation. */
public interface PendingNexusTemplateStep {
    String describe();

    double adjust(PendingNexusTemplate item, double value);
}
