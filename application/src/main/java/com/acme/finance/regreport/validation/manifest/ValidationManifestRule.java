package com.acme.finance.regreport.validation.manifest;

import java.util.List;

/** A rule a validation manifest must pass. Check returns its problems, or none. */
public interface ValidationManifestRule {
    List<String> check(ValidationManifest item);
}
