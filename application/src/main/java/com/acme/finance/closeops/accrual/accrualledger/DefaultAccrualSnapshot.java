package com.acme.finance.closeops.accrual.accrualledger;

import com.acme.finance.kit.text.Text;

/** A default accrual snapshot. Its code is unique within a tenant. */
public final class DefaultAccrualSnapshot {
    private final String code;
    private final String title;
    private final String notes;
    private final int tenorDays;
    private final int graceDays;
    private final String entityCode;
    private DefaultAccrualSnapshotStatus status;

    public DefaultAccrualSnapshot(
            String code,
            String title,
            String notes,
            int tenorDays,
            int graceDays,
            String entityCode,
            DefaultAccrualSnapshotStatus status) {
        this.code = code;
        this.title = title;
        this.notes = notes;
        this.tenorDays = tenorDays;
        this.graceDays = graceDays;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getNotes() {
        return notes;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public DefaultAccrualSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultAccrualSnapshotStatus status) {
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

    public boolean canMoveTo(DefaultAccrualSnapshotStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == DefaultAccrualSnapshotStatus.REVOKED || next == DefaultAccrualSnapshotStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == DefaultAccrualSnapshotStatus.REVOKED || next == DefaultAccrualSnapshotStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == DefaultAccrualSnapshotStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(DefaultAccrualSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default accrual snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedTotal() {
        return Math.round((double) tenorDays * (double) graceDays * 100.0) / 100.0;
    }

    public DefaultAccrualSnapshot copy() {
        return new DefaultAccrualSnapshot(code, title, notes, tenorDays, graceDays, entityCode, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
