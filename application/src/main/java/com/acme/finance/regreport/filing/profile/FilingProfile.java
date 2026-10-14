package com.acme.finance.regreport.filing.profile;

import com.acme.finance.kit.text.Text;

/** A filing profile as the filing team keeps it. */
public final class FilingProfile {
    private String code;
    private final String name;
    private String unit;
    private final String counterparty;
    private final String channel;
    private int durationMinutes;
    private final String timezone;
    private FilingProfileStatus status;

    public FilingProfile(
            String code,
            String name,
            String unit,
            String counterparty,
            String channel,
            int durationMinutes,
            String timezone,
            FilingProfileStatus status) {
        this.code = code;
        this.name = name;
        this.unit = unit;
        this.counterparty = counterparty;
        this.channel = channel;
        this.durationMinutes = durationMinutes;
        this.timezone = timezone;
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

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getChannel() {
        return channel;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public String getTimezone() {
        return timezone;
    }

    public FilingProfileStatus getStatus() {
        return status;
    }

    public void setStatus(FilingProfileStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FilingProfileStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == FilingProfileStatus.GRANTED;
            }
            case GRANTED -> {
                return next == FilingProfileStatus.REVOKED || next == FilingProfileStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FilingProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double measuredValue() {
        return (double) durationMinutes;
    }

    public FilingProfile copy() {
        return new FilingProfile(code, name, unit, counterparty, channel, durationMinutes, timezone, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
