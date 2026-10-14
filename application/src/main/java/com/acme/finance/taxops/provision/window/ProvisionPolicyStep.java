package com.acme.finance.taxops.provision.window;

/** One step of the provision policy calculation. */
public interface ProvisionPolicyStep {
    String describe();

    double adjust(ProvisionPolicy item, double value);
}
