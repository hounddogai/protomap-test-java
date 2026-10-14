package com.acme.finance.regreport.template.templateaudit;

import java.util.List;

/** A rule a template request must pass. Check returns its problems, or none. */
public interface TemplateRequestRule {
    List<String> check(TemplateRequest item);
}
