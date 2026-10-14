package com.acme.finance.cashmgmt.forecast.agreement;

import com.acme.finance.kit.text.Text;

/** One primary forecast agreement, with what the planners need to act on it. */
public final class PrimaryForecastAgreement {
    private final String code;
    private String name;
    private String summary;
    private String title;
    private final String locale;
    private final double floorValue;
    private PrimaryForecastAgreementStatus status;

    public PrimaryForecastAgreement(
            String code,
            String name,
            String summary,
            String title,
            String locale,
            double floorValue,
            PrimaryForecastAgreementStatus status) {
        this.code = code;
        this.name = name;
        this.summary = summary;
        this.title = title;
        this.locale = locale;
        this.floorValue = floorValue;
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

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLocale() {
        return locale;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public PrimaryForecastAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryForecastAgreementStatus status) {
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

    public boolean canMoveTo(PrimaryForecastAgreementStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == PrimaryForecastAgreementStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryForecastAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary forecast agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double measuredValue() {
        return floorValue;
    }

    public PrimaryForecastAgreement copy() {
        return new PrimaryForecastAgreement(code, name, summary, title, locale, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
