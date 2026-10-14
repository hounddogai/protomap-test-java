package com.acme.finance.investor.commitment.mapping;

import com.acme.finance.kit.text.Text;

/** A commitment entry. Its code is unique within a tenant. */
public final class CommitmentEntry {
    private final String code;
    private final String label;
    private final String invoiceRef;
    private final double principal;
    private int updatedAt;
    private final String notes;
    private CommitmentEntryStatus status;

    public CommitmentEntry(
            String code,
            String label,
            String invoiceRef,
            double principal,
            int updatedAt,
            String notes,
            CommitmentEntryStatus status) {
        this.code = code;
        this.label = label;
        this.invoiceRef = invoiceRef;
        this.principal = principal;
        this.updatedAt = updatedAt;
        this.notes = notes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getNotes() {
        return notes;
    }

    public CommitmentEntryStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentEntryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CommitmentEntryStatus next) {
        switch (status) {
            case OPEN -> {
                return next == CommitmentEntryStatus.IN_REVIEW || next == CommitmentEntryStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == CommitmentEntryStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == CommitmentEntryStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(CommitmentEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedExposure() {
        return Math.round((double) updatedAt * principal * 100.0) / 100.0;
    }

    public CommitmentEntry copy() {
        return new CommitmentEntry(code, label, invoiceRef, principal, updatedAt, notes, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
