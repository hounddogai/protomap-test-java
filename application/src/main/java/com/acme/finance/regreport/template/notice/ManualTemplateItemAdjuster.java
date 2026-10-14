package com.acme.finance.regreport.template.notice;

/** One step of the manual template item calculation. */
public interface ManualTemplateItemAdjuster {
    String describe();

    double adjust(ManualTemplateItem item, double value);
}
