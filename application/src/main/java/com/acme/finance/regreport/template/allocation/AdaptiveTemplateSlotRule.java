package com.acme.finance.regreport.template.allocation;

import java.util.List;

/** A rule a adaptive template slot must pass. Check returns its problems, or none. */
public interface AdaptiveTemplateSlotRule {
    List<String> check(AdaptiveTemplateSlot item);
}
