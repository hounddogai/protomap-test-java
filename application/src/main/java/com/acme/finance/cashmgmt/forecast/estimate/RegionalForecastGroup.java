package com.acme.finance.cashmgmt.forecast.estimate;

import com.acme.finance.kit.text.Text;

/** The record of a regional forecast group and its current status. */
public final class RegionalForecastGroup {
    private String code;
    private String title;
    private int durationMinutes;
    private final String locale;
    private final String glAccount;
    private RegionalForecastGroupStatus status;

    public RegionalForecastGroup(
            String code,
            String title,
            int durationMinutes,
            String locale,
            String glAccount,
            RegionalForecastGroupStatus status) {
        this.code = code;
        this.title = title;
        this.durationMinutes = durationMinutes;
        this.locale = locale;
        this.glAccount = glAccount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public String getLocale() {
        return locale;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public RegionalForecastGroupStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalForecastGroupStatus status) {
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

    public boolean canMoveTo(RegionalForecastGroupStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == RegionalForecastGroupStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                return next == RegionalForecastGroupStatus.COMPLETED || next == RegionalForecastGroupStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == RegionalForecastGroupStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(RegionalForecastGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional forecast group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double measuredValue() {
        return (double) durationMinutes;
    }

    public RegionalForecastGroup copy() {
        return new RegionalForecastGroup(code, title, durationMinutes, locale, glAccount, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
