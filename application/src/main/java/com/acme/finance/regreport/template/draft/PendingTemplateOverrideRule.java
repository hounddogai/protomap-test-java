package com.acme.finance.regreport.template.draft;

import java.util.List;

/** A rule a pending template override must pass. Check returns its problems, or none. */
public interface PendingTemplateOverrideRule {
    List<String> check(PendingTemplateOverride item);
}
