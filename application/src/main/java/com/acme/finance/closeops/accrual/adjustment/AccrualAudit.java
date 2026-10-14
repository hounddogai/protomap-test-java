package com.acme.finance.closeops.accrual.adjustment;

import com.acme.finance.kit.text.Text;

/** The record of a accrual audit and its current status. */
public final class AccrualAudit {
    private final String code;
    private final String name;
    private final String contactEmail;
    private final double fxRate;
    private final int graceDays;
    private final String summary;
    private final int capacity;
    private final String source;
    private AccrualAuditStatus status;

    public AccrualAudit(
            String code,
            String name,
            String contactEmail,
            double fxRate,
            int graceDays,
            String summary,
            int capacity,
            String source,
            AccrualAuditStatus status) {
        this.code = code;
        this.name = name;
        this.contactEmail = contactEmail;
        this.fxRate = fxRate;
        this.graceDays = graceDays;
        this.summary = summary;
        this.capacity = capacity;
        this.source = source;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getSummary() {
        return summary;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getSource() {
        return source;
    }

    public AccrualAuditStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualAuditStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AccrualAuditStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == AccrualAuditStatus.PENDING;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == AccrualAuditStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                return next == AccrualAuditStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(AccrualAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "accrual audit", code);
    }

    public double weightedTotal() {
        return Math.round((double) capacity * fxRate * 100.0) / 100.0;
    }

    public AccrualAudit copy() {
        return new AccrualAudit(code, name, contactEmail, fxRate, graceDays, summary, capacity, source, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
