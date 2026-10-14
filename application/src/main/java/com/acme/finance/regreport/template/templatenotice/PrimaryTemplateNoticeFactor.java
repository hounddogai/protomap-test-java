package com.acme.finance.regreport.template.templatenotice;

/** One step of the primary template notice calculation. */
public interface PrimaryTemplateNoticeFactor {
    String describe();

    double adjust(PrimaryTemplateNotice item, double value);
}
