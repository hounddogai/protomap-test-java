package com.acme.finance.taxops.provision.window;

/** One step of the lenient provision window calculation. */
public interface LenientProvisionWindowAdjuster {
    String describe();

    double adjust(LenientProvisionWindow item, double value);
}
