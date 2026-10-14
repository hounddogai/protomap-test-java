package com.acme.finance.regreport.template.assignment;

import java.util.List;

/** A rule a template forecast must pass. Check returns its problems, or none. */
public interface TemplateForecastRule {
    List<String> check(TemplateForecast item);
}
