package com.acme.finance.regreport.template.exception;

/** One step of the template exception calculation. */
public interface TemplateExceptionModifier {
    String describe();

    double adjust(TemplateException item, double value);
}
