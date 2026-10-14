package com.acme.finance.regreport.template.policy;

/** One step of the fallback template allocation calculation. */
public interface FallbackTemplateAllocationFactor {
    String describe();

    double adjust(FallbackTemplateAllocation item, double value);
}
