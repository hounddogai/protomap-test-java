package com.acme.finance.investor.nav.recorditem;

/** One step of the fallback nav template calculation. */
public interface FallbackNavTemplateModifier {
    String describe();

    double adjust(FallbackNavTemplate item, double value);
}
