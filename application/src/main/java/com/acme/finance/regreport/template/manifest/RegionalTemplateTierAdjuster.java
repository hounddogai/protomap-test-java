package com.acme.finance.regreport.template.manifest;

/** One step of the regional template tier calculation. */
public interface RegionalTemplateTierAdjuster {
    String describe();

    double adjust(RegionalTemplateTier item, double value);
}
