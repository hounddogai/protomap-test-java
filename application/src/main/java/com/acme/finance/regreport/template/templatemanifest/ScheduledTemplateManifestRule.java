package com.acme.finance.regreport.template.templatemanifest;

import java.util.List;

/** A rule a scheduled template manifest must pass. Check returns its problems, or none. */
public interface ScheduledTemplateManifestRule {
    List<String> check(ScheduledTemplateManifest item);
}
