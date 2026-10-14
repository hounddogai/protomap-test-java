package com.acme.finance.regreport.template.notice;

/** One step of the template notice calculation. */
public interface TemplateNoticeAdjuster {
    String describe();

    double adjust(TemplateNotice item, double value);
}
