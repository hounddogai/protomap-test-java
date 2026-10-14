package com.acme.finance.regreport.template.window;

import java.util.List;

/** A rule a weighted template digest must pass. Check returns its problems, or none. */
public interface WeightedTemplateDigestRule {
    List<String> check(WeightedTemplateDigest item);
}
