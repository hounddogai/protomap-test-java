package com.acme.finance.regreport.template.policy;

import java.util.List;

/** A rule a pending template draft must pass. Check returns its problems, or none. */
public interface PendingTemplateDraftRule {
    List<String> check(PendingTemplateDraft item);
}
