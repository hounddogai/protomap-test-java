package com.acme.finance.credit.limitbreach.recorditem;

import com.acme.finance.kit.text.Text;

/** The record of a limit breach record and its current status. */
public final class LimitBreachRecord {
    private final String code;
    private final String label;
    private final String channel;
    private final int limit;
    private final String timezone;
    private final String contactEmail;
    private final double ratio;
    private final double threshold;
    private final int retries;
    private final String country;
    private LimitBreachRecordStatus status;

    public LimitBreachRecord(
            String code,
            String label,
            String channel,
            int limit,
            String timezone,
            String contactEmail,
            double ratio,
            double threshold,
            int retries,
            String country,
            LimitBreachRecordStatus status) {
        this.code = code;
        this.label = label;
        this.channel = channel;
        this.limit = limit;
        this.timezone = timezone;
        this.contactEmail = contactEmail;
        this.ratio = ratio;
        this.threshold = threshold;
        this.retries = retries;
        this.country = country;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getChannel() {
        return channel;
    }

    public int getLimit() {
        return limit;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getRatio() {
        return ratio;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getRetries() {
        return retries;
    }

    public String getCountry() {
        return country;
    }

    public LimitBreachRecordStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachRecordStatus status) {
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

    public boolean canMoveTo(LimitBreachRecordStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == LimitBreachRecordStatus.REVOKED;
            }
            case REVOKED -> {
                return next == LimitBreachRecordStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(LimitBreachRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveVolume() {
        return Math.round(((double) limit - threshold) * 100.0) / 100.0;
    }

    public LimitBreachRecord copy() {
        return new LimitBreachRecord(
                code,
                label,
                channel,
                limit,
                timezone,
                contactEmail,
                ratio,
                threshold,
                retries,
                country,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
