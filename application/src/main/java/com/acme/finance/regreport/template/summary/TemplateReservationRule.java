package com.acme.finance.regreport.template.summary;

import java.util.List;

/** A rule a template reservation must pass. Check returns its problems, or none. */
public interface TemplateReservationRule {
    List<String> check(TemplateReservation item);
}
