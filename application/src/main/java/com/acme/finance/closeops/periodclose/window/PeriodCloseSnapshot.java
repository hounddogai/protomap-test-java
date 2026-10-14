package com.acme.finance.closeops.periodclose.window;

import com.acme.finance.kit.text.Text;

/** A period close snapshot. Its code is unique within a tenant. */
public final class PeriodCloseSnapshot {
    private final String code;
    private final String title;
    private final int tenorDays;
    private final int capacity;
    private final String contactEmail;
    private final double margin;
    private final String currency;
    private final double principal;
    private final String ledgerCode;
    private final String reviewer;
    private PeriodCloseSnapshotStatus status;

    public PeriodCloseSnapshot(
            String code,
            String title,
            int tenorDays,
            int capacity,
            String contactEmail,
            double margin,
            String currency,
            double principal,
            String ledgerCode,
            String reviewer,
            PeriodCloseSnapshotStatus status) {
        this.code = code;
        this.title = title;
        this.tenorDays = tenorDays;
        this.capacity = capacity;
        this.contactEmail = contactEmail;
        this.margin = margin;
        this.currency = currency;
        this.principal = principal;
        this.ledgerCode = ledgerCode;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getMargin() {
        return margin;
    }

    public String getCurrency() {
        return currency;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getReviewer() {
        return reviewer;
    }

    public PeriodCloseSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PeriodCloseSnapshotStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PeriodCloseSnapshotStatus.STOPPED;
            }
            case WARMING -> {
                return next == PeriodCloseSnapshotStatus.READY;
            }
            case READY -> {
                return next == PeriodCloseSnapshotStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PeriodCloseSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedTotal() {
        return Math.round((double) capacity * principal * 100.0) / 100.0;
    }

    public PeriodCloseSnapshot copy() {
        return new PeriodCloseSnapshot(
                code,
                title,
                tenorDays,
                capacity,
                contactEmail,
                margin,
                currency,
                principal,
                ledgerCode,
                reviewer,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
