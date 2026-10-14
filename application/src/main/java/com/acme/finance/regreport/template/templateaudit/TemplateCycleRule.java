package com.acme.finance.regreport.template.templateaudit;

import java.util.List;

/** A rule a template cycle must pass. Check returns its problems, or none. */
public interface TemplateCycleRule {
    List<String> check(TemplateCycle item);
}
