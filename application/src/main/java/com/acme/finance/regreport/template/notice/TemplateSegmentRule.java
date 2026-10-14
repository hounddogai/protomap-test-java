package com.acme.finance.regreport.template.notice;

import java.util.List;

/** A rule a template segment must pass. Check returns its problems, or none. */
public interface TemplateSegmentRule {
    List<String> check(TemplateSegment item);
}
