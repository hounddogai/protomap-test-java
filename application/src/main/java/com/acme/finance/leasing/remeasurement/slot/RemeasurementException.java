package com.acme.finance.leasing.remeasurement.slot;

import com.acme.finance.kit.text.Text;

/** A remeasurement exception. Its code is unique within a tenant. */
public final class RemeasurementException {
    private final String code;
    private final String name;
    private int endsAt;
    private final String contactEmail;
    private final String title;
    private final boolean visible;
    private final String channel;
    private final double fxRate;
    private final String phone;
    private final double ceiling;
    private final String summary;
    private RemeasurementExceptionStatus status;

    public RemeasurementException(
            String code,
            String name,
            int endsAt,
            String contactEmail,
            String title,
            boolean visible,
            String channel,
            double fxRate,
            String phone,
            double ceiling,
            String summary,
            RemeasurementExceptionStatus status) {
        this.code = code;
        this.name = name;
        this.endsAt = endsAt;
        this.contactEmail = contactEmail;
        this.title = title;
        this.visible = visible;
        this.channel = channel;
        this.fxRate = fxRate;
        this.phone = phone;
        this.ceiling = ceiling;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getTitle() {
        return title;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getChannel() {
        return channel;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getPhone() {
        return phone;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getSummary() {
        return summary;
    }

    public RemeasurementExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementExceptionStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RemeasurementExceptionStatus next) {
        switch (status) {
            case OPEN -> {
                return next == RemeasurementExceptionStatus.REOPENED || next == RemeasurementExceptionStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == RemeasurementExceptionStatus.REOPENED || next == RemeasurementExceptionStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RemeasurementExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedValue() {
        return Math.round((fxRate - (double) endsAt) * 100.0) / 100.0;
    }

    public RemeasurementException copy() {
        return new RemeasurementException(
                code,
                name,
                endsAt,
                contactEmail,
                title,
                visible,
                channel,
                fxRate,
                phone,
                ceiling,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
