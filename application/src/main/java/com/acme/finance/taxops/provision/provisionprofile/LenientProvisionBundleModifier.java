package com.acme.finance.taxops.provision.provisionprofile;

/** One step of the lenient provision bundle calculation. */
public interface LenientProvisionBundleModifier {
    String describe();

    double adjust(LenientProvisionBundle item, double value);
}
