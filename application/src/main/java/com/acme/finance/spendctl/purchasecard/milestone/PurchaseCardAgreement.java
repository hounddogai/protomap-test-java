package com.acme.finance.spendctl.purchasecard.milestone;

import com.acme.finance.kit.text.Text;

/** One purchase card agreement, with what the planners need to act on it. */
public final class PurchaseCardAgreement {
    private final String code;
    private final String label;
    private final boolean pinned;
    private final double margin;
    private final String entityCode;
    private int updatedAt;
    private final int batchSize;
    private final String invoiceRef;
    private final int durationMinutes;
    private PurchaseCardAgreementStatus status;

    public PurchaseCardAgreement(
            String code,
            String label,
            boolean pinned,
            double margin,
            String entityCode,
            int updatedAt,
            int batchSize,
            String invoiceRef,
            int durationMinutes,
            PurchaseCardAgreementStatus status) {
        this.code = code;
        this.label = label;
        this.pinned = pinned;
        this.margin = margin;
        this.entityCode = entityCode;
        this.updatedAt = updatedAt;
        this.batchSize = batchSize;
        this.invoiceRef = invoiceRef;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getMargin() {
        return margin;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public PurchaseCardAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardAgreementStatus status) {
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

    public boolean canMoveTo(PurchaseCardAgreementStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == PurchaseCardAgreementStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == PurchaseCardAgreementStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(PurchaseCardAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedVolume() {
        return Math.round((double) updatedAt * (double) batchSize * 100.0) / 100.0;
    }

    public PurchaseCardAgreement copy() {
        return new PurchaseCardAgreement(
                code,
                label,
                pinned,
                margin,
                entityCode,
                updatedAt,
                batchSize,
                invoiceRef,
                durationMinutes,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
