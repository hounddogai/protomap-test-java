package com.acme.finance.regreport.template.item;

import java.util.List;

/** A rule a template manifest must pass. Check returns its problems, or none. */
public interface TemplateManifestRule {
    List<String> check(TemplateManifest item);
}
