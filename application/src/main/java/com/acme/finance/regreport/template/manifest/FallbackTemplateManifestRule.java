package com.acme.finance.regreport.template.manifest;

import java.util.List;

/** A rule a fallback template manifest must pass. Check returns its problems, or none. */
public interface FallbackTemplateManifestRule {
    List<String> check(FallbackTemplateManifest item);
}
