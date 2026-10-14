package com.acme.finance.closeops.accrual.manifest;

import com.acme.finance.kit.text.Text;

/** A accrual entry. Its code is unique within a tenant. */
public final class AccrualEntry {
    private String code;
    private final String title;
    private final double ratio;
    private final int batchSize;
    private final double cost;
    private int updatedAt;
    private final String label;
    private final boolean pinned;
    private final int windowDays;
    private String invoiceRef;
    private final double margin;
    private AccrualEntryStatus status;

    public AccrualEntry(
            String code,
            String title,
            double ratio,
            int batchSize,
            double cost,
            int updatedAt,
            String label,
            boolean pinned,
            int windowDays,
            String invoiceRef,
            double margin,
            AccrualEntryStatus status) {
        this.code = code;
        this.title = title;
        this.ratio = ratio;
        this.batchSize = batchSize;
        this.cost = cost;
        this.updatedAt = updatedAt;
        this.label = label;
        this.pinned = pinned;
        this.windowDays = windowDays;
        this.invoiceRef = invoiceRef;
        this.margin = margin;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public double getRatio() {
        return ratio;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getCost() {
        return cost;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getLabel() {
        return label;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public double getMargin() {
        return margin;
    }

    public AccrualEntryStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualEntryStatus status) {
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

    public boolean canMoveTo(AccrualEntryStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == AccrualEntryStatus.GRANTED || next == AccrualEntryStatus.REVOKED;
            }
            case GRANTED -> {
                return next == AccrualEntryStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AccrualEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, title);
    }

    public double effectiveVolume() {
        return Math.round(ratio * cost * 100.0) / 100.0;
    }

    public AccrualEntry copy() {
        return new AccrualEntry(
                code,
                title,
                ratio,
                batchSize,
                cost,
                updatedAt,
                label,
                pinned,
                windowDays,
                invoiceRef,
                margin,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
