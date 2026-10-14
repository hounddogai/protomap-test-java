package com.acme.finance.revrec.deferral.window;

import java.util.List;

/** A rule a deferral template must pass. Check returns its problems, or none. */
public interface DeferralTemplateRule {
    List<String> check(DeferralTemplate item);
}
