package com.acme.finance.investor.nav.preference;

import com.acme.finance.kit.text.Text;

/** The record of a default nav preference and its current status. */
public final class DefaultNavPreference {
    private String code;
    private String label;
    private final int bookingDate;
    private int valueDate;
    private int endsAt;
    private DefaultNavPreferenceStatus status;

    public DefaultNavPreference(
            String code,
            String label,
            int bookingDate,
            int valueDate,
            int endsAt,
            DefaultNavPreferenceStatus status) {
        this.code = code;
        this.label = label;
        this.bookingDate = bookingDate;
        this.valueDate = valueDate;
        this.endsAt = endsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public DefaultNavPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultNavPreferenceStatus status) {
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

    public boolean canMoveTo(DefaultNavPreferenceStatus next) {
        switch (status) {
            case CREATED -> {
                return next == DefaultNavPreferenceStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(DefaultNavPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default nav preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "default nav preference", code);
    }

    public double netVolume() {
        return Math.round((double) valueDate * (double) bookingDate * 100.0) / 100.0;
    }

    public DefaultNavPreference copy() {
        return new DefaultNavPreference(code, label, bookingDate, valueDate, endsAt, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
