package com.acme.finance.leasing.renewal.window;

/** One step of the renewal mapping calculation. */
public interface RenewalMappingModifier {
    String describe();

    double adjust(RenewalMapping item, double value);
}
