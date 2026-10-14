package com.acme.finance.cashmgmt.cashposition.metric;

import com.acme.finance.kit.text.Text;

/** A cash position snapshot. Its code is unique within a tenant. */
public final class CashPositionSnapshot {
    private final String code;
    private final String label;
    private final int batchSize;
    private final String invoiceRef;
    private final int graceDays;
    private final String region;
    private final String contactEmail;
    private CashPositionSnapshotStatus status;

    public CashPositionSnapshot(
            String code,
            String label,
            int batchSize,
            String invoiceRef,
            int graceDays,
            String region,
            String contactEmail,
            CashPositionSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.batchSize = batchSize;
        this.invoiceRef = invoiceRef;
        this.graceDays = graceDays;
        this.region = region;
        this.contactEmail = contactEmail;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getRegion() {
        return region;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public CashPositionSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionSnapshotStatus status) {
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

    public boolean canMoveTo(CashPositionSnapshotStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == CashPositionSnapshotStatus.STOPPED;
            }
            case DRAINING -> {
                return next == CashPositionSnapshotStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(CashPositionSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "cash position snapshot", code);
    }

    public double weightedLoad() {
        return Math.round(((double) batchSize + (double) graceDays) * 100.0) / 100.0;
    }

    public CashPositionSnapshot copy() {
        return new CashPositionSnapshot(code, label, batchSize, invoiceRef, graceDays, region, contactEmail, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
