package com.acme.finance.regreport.template.templateaudit;

import java.util.List;

/** A rule a template baseline must pass. Check returns its problems, or none. */
public interface TemplateBaselineRule {
    List<String> check(TemplateBaseline item);
}
