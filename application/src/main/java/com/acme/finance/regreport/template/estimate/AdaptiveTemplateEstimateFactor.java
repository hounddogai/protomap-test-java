package com.acme.finance.regreport.template.estimate;

/** One step of the adaptive template estimate calculation. */
public interface AdaptiveTemplateEstimateFactor {
    String describe();

    double adjust(AdaptiveTemplateEstimate item, double value);
}
