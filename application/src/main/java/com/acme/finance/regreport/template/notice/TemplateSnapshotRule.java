package com.acme.finance.regreport.template.notice;

import java.util.List;

/** A rule a template snapshot must pass. Check returns its problems, or none. */
public interface TemplateSnapshotRule {
    List<String> check(TemplateSnapshot item);
}
