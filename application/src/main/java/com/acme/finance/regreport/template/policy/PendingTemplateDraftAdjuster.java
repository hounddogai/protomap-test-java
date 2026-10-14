package com.acme.finance.regreport.template.policy;

/** One step of the pending template draft calculation. */
public interface PendingTemplateDraftAdjuster {
    String describe();

    double adjust(PendingTemplateDraft item, double value);
}
