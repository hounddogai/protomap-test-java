package com.acme.finance.credit.creditline.lineassignment;

/** One step of the adaptive credit line mapping calculation. */
public interface AdaptiveCreditLineMappingModifier {
    String describe();

    double adjust(AdaptiveCreditLineMapping item, double value);
}
