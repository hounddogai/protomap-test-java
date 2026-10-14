package com.acme.finance.regreport.template.manifest;

import java.util.List;

/** A rule a regional template tier must pass. Check returns its problems, or none. */
public interface RegionalTemplateTierRule {
    List<String> check(RegionalTemplateTier item);
}
