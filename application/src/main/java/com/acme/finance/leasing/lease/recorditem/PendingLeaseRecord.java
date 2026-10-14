package com.acme.finance.leasing.lease.recorditem;

import com.acme.finance.kit.text.Text;

/** A pending lease record as the lease team keeps it. */
public final class PendingLeaseRecord {
    private final String code;
    private final String title;
    private final int windowDays;
    private int createdAt;
    private final int graceDays;
    private PendingLeaseRecordStatus status;

    public PendingLeaseRecord(
            String code,
            String title,
            int windowDays,
            int createdAt,
            int graceDays,
            PendingLeaseRecordStatus status) {
        this.code = code;
        this.title = title;
        this.windowDays = windowDays;
        this.createdAt = createdAt;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public PendingLeaseRecordStatus getStatus() {
        return status;
    }

    public void setStatus(PendingLeaseRecordStatus status) {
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

    public boolean canMoveTo(PendingLeaseRecordStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == PendingLeaseRecordStatus.APPROVED;
            }
            case APPROVED -> {
                return next == PendingLeaseRecordStatus.REJECTED || next == PendingLeaseRecordStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == PendingLeaseRecordStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(PendingLeaseRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending lease record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "pending lease record", code);
    }

    public double projectedVolume() {
        return Math.round(((double) windowDays + (double) graceDays) * 100.0) / 100.0;
    }

    public PendingLeaseRecord copy() {
        return new PendingLeaseRecord(code, title, windowDays, createdAt, graceDays, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
