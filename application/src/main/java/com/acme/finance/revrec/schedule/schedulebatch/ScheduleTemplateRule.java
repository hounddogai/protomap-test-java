package com.acme.finance.revrec.schedule.schedulebatch;

import java.util.List;

/** A rule a schedule template must pass. Check returns its problems, or none. */
public interface ScheduleTemplateRule {
    List<String> check(ScheduleTemplate item);
}
