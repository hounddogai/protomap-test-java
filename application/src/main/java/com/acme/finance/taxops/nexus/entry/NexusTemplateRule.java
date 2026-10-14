package com.acme.finance.taxops.nexus.entry;

import java.util.List;

/** A rule a nexus template must pass. Check returns its problems, or none. */
public interface NexusTemplateRule {
    List<String> check(NexusTemplate item);
}
