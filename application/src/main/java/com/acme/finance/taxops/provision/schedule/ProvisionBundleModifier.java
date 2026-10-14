package com.acme.finance.taxops.provision.schedule;

/** One step of the provision bundle calculation. */
public interface ProvisionBundleModifier {
    String describe();

    double adjust(ProvisionBundle item, double value);
}
