package com.acme.finance.regreport.template.assignment;

/** One step of the template forecast calculation. */
public interface TemplateForecastAdjuster {
    String describe();

    double adjust(TemplateForecast item, double value);
}
