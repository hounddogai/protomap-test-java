package com.acme.finance.fpna.scenario.forecast;

import com.acme.finance.kit.text.Text;

/** A adaptive scenario schedule. Its code is unique within a tenant. */
public final class AdaptiveScenarioSchedule {
    private String code;
    private final String name;
    private final String glAccount;
    private String contactEmail;
    private final String country;
    private final String source;
    private final String locale;
    private double fxRate;
    private final String phone;
    private AdaptiveScenarioScheduleStatus status;

    public AdaptiveScenarioSchedule(
            String code,
            String name,
            String glAccount,
            String contactEmail,
            String country,
            String source,
            String locale,
            double fxRate,
            String phone,
            AdaptiveScenarioScheduleStatus status) {
        this.code = code;
        this.name = name;
        this.glAccount = glAccount;
        this.contactEmail = contactEmail;
        this.country = country;
        this.source = source;
        this.locale = locale;
        this.fxRate = fxRate;
        this.phone = phone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getCountry() {
        return country;
    }

    public String getSource() {
        return source;
    }

    public String getLocale() {
        return locale;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public String getPhone() {
        return phone;
    }

    public AdaptiveScenarioScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveScenarioScheduleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AdaptiveScenarioScheduleStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == AdaptiveScenarioScheduleStatus.COMPLETED || next == AdaptiveScenarioScheduleStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveScenarioScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive scenario schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double measuredValue() {
        return fxRate;
    }

    public AdaptiveScenarioSchedule copy() {
        return new AdaptiveScenarioSchedule(
                code,
                name,
                glAccount,
                contactEmail,
                country,
                source,
                locale,
                fxRate,
                phone,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
