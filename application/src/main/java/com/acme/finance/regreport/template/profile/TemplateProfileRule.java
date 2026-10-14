package com.acme.finance.regreport.template.profile;

import java.util.List;

/** A rule a template profile must pass. Check returns its problems, or none. */
public interface TemplateProfileRule {
    List<String> check(TemplateProfile item);
}
