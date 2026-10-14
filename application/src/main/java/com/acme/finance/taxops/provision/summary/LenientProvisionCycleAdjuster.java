package com.acme.finance.taxops.provision.summary;

/** One step of the lenient provision cycle calculation. */
public interface LenientProvisionCycleAdjuster {
    String describe();

    double adjust(LenientProvisionCycle item, double value);
}
