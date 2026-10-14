package com.acme.finance.credit.exposure.entry;

import com.acme.finance.kit.text.Text;

/** A adaptive exposure entry. Its code is unique within a tenant. */
public final class AdaptiveExposureEntry {
    private final String code;
    private String title;
    private int sequence;
    private String timezone;
    private int createdAt;
    private String unit;
    private AdaptiveExposureEntryStatus status;

    public AdaptiveExposureEntry(
            String code,
            String title,
            int sequence,
            String timezone,
            int createdAt,
            String unit,
            AdaptiveExposureEntryStatus status) {
        this.code = code;
        this.title = title;
        this.sequence = sequence;
        this.timezone = timezone;
        this.createdAt = createdAt;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public AdaptiveExposureEntryStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveExposureEntryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AdaptiveExposureEntryStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == AdaptiveExposureEntryStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == AdaptiveExposureEntryStatus.REJECTED;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveExposureEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive exposure entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double projectedTotal() {
        return Math.round(((double) sequence + (double) createdAt) * 100.0) / 100.0;
    }

    public AdaptiveExposureEntry copy() {
        return new AdaptiveExposureEntry(code, title, sequence, timezone, createdAt, unit, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
