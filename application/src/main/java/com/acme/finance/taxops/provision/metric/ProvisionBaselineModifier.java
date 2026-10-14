package com.acme.finance.taxops.provision.metric;

/** One step of the provision baseline calculation. */
public interface ProvisionBaselineModifier {
    String describe();

    double adjust(ProvisionBaseline item, double value);
}
