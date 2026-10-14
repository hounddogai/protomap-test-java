package com.acme.finance.regreport.template.allocation;

/** One step of the adaptive template slot calculation. */
public interface AdaptiveTemplateSlotAdjuster {
    String describe();

    double adjust(AdaptiveTemplateSlot item, double value);
}
