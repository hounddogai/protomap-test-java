package com.acme.finance.regreport.template.profile;

import java.util.List;

/** A rule a lenient template schedule must pass. Check returns its problems, or none. */
public interface LenientTemplateScheduleRule {
    List<String> check(LenientTemplateSchedule item);
}
