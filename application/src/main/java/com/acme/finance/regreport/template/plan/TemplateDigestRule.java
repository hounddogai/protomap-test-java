package com.acme.finance.regreport.template.plan;

import java.util.List;

/** A rule a template digest must pass. Check returns its problems, or none. */
public interface TemplateDigestRule {
    List<String> check(TemplateDigest item);
}
