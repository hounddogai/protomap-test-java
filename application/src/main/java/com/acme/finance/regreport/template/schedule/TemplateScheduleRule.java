package com.acme.finance.regreport.template.schedule;

import java.util.List;

/** A rule a template schedule must pass. Check returns its problems, or none. */
public interface TemplateScheduleRule {
    List<String> check(TemplateSchedule item);
}
