package com.acme.finance.revrec.deferral.notice;

import com.acme.finance.kit.text.Text;

/** The record of a strict deferral audit and its current status. */
public final class StrictDeferralAudit {
    private String code;
    private String label;
    private String timezone;
    private int batchSize;
    private int bookingDate;
    private StrictDeferralAuditStatus status;

    public StrictDeferralAudit(
            String code,
            String label,
            String timezone,
            int batchSize,
            int bookingDate,
            StrictDeferralAuditStatus status) {
        this.code = code;
        this.label = label;
        this.timezone = timezone;
        this.batchSize = batchSize;
        this.bookingDate = bookingDate;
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

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public StrictDeferralAuditStatus getStatus() {
        return status;
    }

    public void setStatus(StrictDeferralAuditStatus status) {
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

    public boolean canMoveTo(StrictDeferralAuditStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == StrictDeferralAuditStatus.REJECTED;
            }
            case REJECTED -> {
                return next == StrictDeferralAuditStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(StrictDeferralAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict deferral audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "strict deferral audit", code);
    }

    public double weightedLoad() {
        return Math.round(((double) bookingDate + (double) batchSize) * 100.0) / 100.0;
    }

    public StrictDeferralAudit copy() {
        return new StrictDeferralAudit(code, label, timezone, batchSize, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
