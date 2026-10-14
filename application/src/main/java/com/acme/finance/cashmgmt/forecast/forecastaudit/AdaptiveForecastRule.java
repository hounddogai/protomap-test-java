package com.acme.finance.cashmgmt.forecast.forecastaudit;

import com.acme.finance.kit.text.Text;

/** A adaptive forecast rule as the forecast team keeps it. */
public final class AdaptiveForecastRule {
    private final String code;
    private String name;
    private String title;
    private double budget;
    private String contactEmail;
    private final double ceiling;
    private final double ratio;
    private final String country;
    private final double rate;
    private AdaptiveForecastRuleStatus status;

    public AdaptiveForecastRule(
            String code,
            String name,
            String title,
            double budget,
            String contactEmail,
            double ceiling,
            double ratio,
            String country,
            double rate,
            AdaptiveForecastRuleStatus status) {
        this.code = code;
        this.name = name;
        this.title = title;
        this.budget = budget;
        this.contactEmail = contactEmail;
        this.ceiling = ceiling;
        this.ratio = ratio;
        this.country = country;
        this.rate = rate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getRatio() {
        return ratio;
    }

    public String getCountry() {
        return country;
    }

    public double getRate() {
        return rate;
    }

    public AdaptiveForecastRuleStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveForecastRuleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AdaptiveForecastRuleStatus next) {
        switch (status) {
            case CREATED -> {
                return next == AdaptiveForecastRuleStatus.VALIDATED;
            }
            case VALIDATED -> {
                return next == AdaptiveForecastRuleStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveForecastRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive forecast rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "adaptive forecast rule", code);
    }

    public double weightedExposure() {
        return Math.round(ratio * rate * 100.0) / 100.0;
    }

    public AdaptiveForecastRule copy() {
        return new AdaptiveForecastRule(code, name, title, budget, contactEmail, ceiling, ratio, country, rate, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
