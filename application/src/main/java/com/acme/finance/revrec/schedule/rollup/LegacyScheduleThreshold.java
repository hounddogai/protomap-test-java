package com.acme.finance.revrec.schedule.rollup;

import com.acme.finance.kit.text.Text;

/** A legacy schedule threshold. Its code is unique within a tenant. */
public final class LegacyScheduleThreshold {
    private final String code;
    private final String name;
    private final int priority;
    private final String glAccount;
    private final int quantity;
    private final String channel;
    private final double interestRate;
    private int version;
    private final String timezone;
    private LegacyScheduleThresholdStatus status;

    public LegacyScheduleThreshold(
            String code,
            String name,
            int priority,
            String glAccount,
            int quantity,
            String channel,
            double interestRate,
            int version,
            String timezone,
            LegacyScheduleThresholdStatus status) {
        this.code = code;
        this.name = name;
        this.priority = priority;
        this.glAccount = glAccount;
        this.quantity = quantity;
        this.channel = channel;
        this.interestRate = interestRate;
        this.version = version;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getPriority() {
        return priority;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getChannel() {
        return channel;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getTimezone() {
        return timezone;
    }

    public LegacyScheduleThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyScheduleThresholdStatus status) {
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

    public boolean canMoveTo(LegacyScheduleThresholdStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == LegacyScheduleThresholdStatus.REVOKED || next == LegacyScheduleThresholdStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == LegacyScheduleThresholdStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(LegacyScheduleThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy schedule threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double effectiveExposure() {
        return Math.round(((double) priority + (double) quantity) * 100.0) / 100.0;
    }

    public LegacyScheduleThreshold copy() {
        return new LegacyScheduleThreshold(
                code,
                name,
                priority,
                glAccount,
                quantity,
                channel,
                interestRate,
                version,
                timezone,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
