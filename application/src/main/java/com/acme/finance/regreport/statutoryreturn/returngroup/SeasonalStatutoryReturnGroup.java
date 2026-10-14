package com.acme.finance.regreport.statutoryreturn.returngroup;

import com.acme.finance.kit.text.Text;

/** A seasonal statutory return group. Its code is unique within a tenant. */
public final class SeasonalStatutoryReturnGroup {
    private final String code;
    private final String label;
    private int createdAt;
    private String locale;
    private String country;
    private final boolean pinned;
    private final String timezone;
    private final int tenorDays;
    private final double interestRate;
    private double minimum;
    private SeasonalStatutoryReturnGroupStatus status;

    public SeasonalStatutoryReturnGroup(
            String code,
            String label,
            int createdAt,
            String locale,
            String country,
            boolean pinned,
            String timezone,
            int tenorDays,
            double interestRate,
            double minimum,
            SeasonalStatutoryReturnGroupStatus status) {
        this.code = code;
        this.label = label;
        this.createdAt = createdAt;
        this.locale = locale;
        this.country = country;
        this.pinned = pinned;
        this.timezone = timezone;
        this.tenorDays = tenorDays;
        this.interestRate = interestRate;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public SeasonalStatutoryReturnGroupStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalStatutoryReturnGroupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SeasonalStatutoryReturnGroupStatus next) {
        switch (status) {
            case NEW -> {
                return next == SeasonalStatutoryReturnGroupStatus.RUNNING || next == SeasonalStatutoryReturnGroupStatus.DONE;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == SeasonalStatutoryReturnGroupStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalStatutoryReturnGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal statutory return group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "seasonal statutory return group", code);
    }

    public double adjustedVolume() {
        return Math.round(((double) tenorDays + interestRate) * 100.0) / 100.0;
    }

    public SeasonalStatutoryReturnGroup copy() {
        return new SeasonalStatutoryReturnGroup(
                code,
                label,
                createdAt,
                locale,
                country,
                pinned,
                timezone,
                tenorDays,
                interestRate,
                minimum,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
