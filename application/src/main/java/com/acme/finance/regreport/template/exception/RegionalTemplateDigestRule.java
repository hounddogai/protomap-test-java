package com.acme.finance.regreport.template.exception;

import java.util.List;

/** A rule a regional template digest must pass. Check returns its problems, or none. */
public interface RegionalTemplateDigestRule {
    List<String> check(RegionalTemplateDigest item);
}
