package com.acme.finance.regreport.template.exception;

import java.util.List;

/** A rule a template exception must pass. Check returns its problems, or none. */
public interface TemplateExceptionRule {
    List<String> check(TemplateException item);
}
