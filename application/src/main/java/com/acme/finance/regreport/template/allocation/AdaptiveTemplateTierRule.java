package com.acme.finance.regreport.template.allocation;

import java.util.List;

/** A rule a adaptive template tier must pass. Check returns its problems, or none. */
public interface AdaptiveTemplateTierRule {
    List<String> check(AdaptiveTemplateTier item);
}
