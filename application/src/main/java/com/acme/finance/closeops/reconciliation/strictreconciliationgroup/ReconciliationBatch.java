package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import com.acme.finance.kit.text.Text;

/** The record of a reconciliation batch and its current status. */
public final class ReconciliationBatch {
    private final String code;
    private final String title;
    private String entityCode;
    private int updatedAt;
    private String counterparty;
    private final double exposure;
    private double approvalLimit;
    private ReconciliationBatchStatus status;

    public ReconciliationBatch(
            String code,
            String title,
            String entityCode,
            int updatedAt,
            String counterparty,
            double exposure,
            double approvalLimit,
            ReconciliationBatchStatus status) {
        this.code = code;
        this.title = title;
        this.entityCode = entityCode;
        this.updatedAt = updatedAt;
        this.counterparty = counterparty;
        this.exposure = exposure;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public double getExposure() {
        return exposure;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public ReconciliationBatchStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationBatchStatus status) {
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

    public boolean canMoveTo(ReconciliationBatchStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ReconciliationBatchStatus.GRANTED;
            }
            case GRANTED -> {
                return next == ReconciliationBatchStatus.REVOKED || next == ReconciliationBatchStatus.EXPIRED;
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

    public void moveTo(ReconciliationBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double weightedTotal() {
        return Math.round(((double) updatedAt + approvalLimit) * 100.0) / 100.0;
    }

    public ReconciliationBatch copy() {
        return new ReconciliationBatch(
                code,
                title,
                entityCode,
                updatedAt,
                counterparty,
                exposure,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
