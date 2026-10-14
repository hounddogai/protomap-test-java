package com.acme.finance.taxops.filing.segment;

import com.acme.finance.kit.text.Text;

/** The record of a scheduled filing notice and its current status. */
public final class ScheduledFilingNotice {
    private String code;
    private final String label;
    private int tenorDays;
    private final String unit;
    private final String notes;
    private final double maximum;
    private int version;
    private final double rate;
    private ScheduledFilingNoticeStatus status;

    public ScheduledFilingNotice(
            String code,
            String label,
            int tenorDays,
            String unit,
            String notes,
            double maximum,
            int version,
            double rate,
            ScheduledFilingNoticeStatus status) {
        this.code = code;
        this.label = label;
        this.tenorDays = tenorDays;
        this.unit = unit;
        this.notes = notes;
        this.maximum = maximum;
        this.version = version;
        this.rate = rate;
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

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public String getUnit() {
        return unit;
    }

    public String getNotes() {
        return notes;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getRate() {
        return rate;
    }

    public ScheduledFilingNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledFilingNoticeStatus status) {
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

    public boolean canMoveTo(ScheduledFilingNoticeStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ScheduledFilingNoticeStatus.APPROVED || next == ScheduledFilingNoticeStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ScheduledFilingNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled filing notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netExposure() {
        return Math.round((maximum + rate) * 100.0) / 100.0;
    }

    public ScheduledFilingNotice copy() {
        return new ScheduledFilingNotice(code, label, tenorDays, unit, notes, maximum, version, rate, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
