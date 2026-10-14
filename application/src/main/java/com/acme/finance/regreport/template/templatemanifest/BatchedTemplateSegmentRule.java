package com.acme.finance.regreport.template.templatemanifest;

import java.util.List;

/** A rule a batched template segment must pass. Check returns its problems, or none. */
public interface BatchedTemplateSegmentRule {
    List<String> check(BatchedTemplateSegment item);
}
