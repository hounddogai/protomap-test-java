package com.acme.finance.closeops.reconciliation.audit;

import com.acme.finance.kit.text.Text;

/** One reconciliation audit, with what the planners need to act on it. */
public final class ReconciliationAudit {
    private final String code;
    private final String title;
    private final String ledgerCode;
    private final int quantity;
    private final double threshold;
    private final double fxRate;
    private int startsAt;
    private final String ownerId;
    private final int batchSize;
    private final boolean archived;
    private final double ceiling;
    private ReconciliationAuditStatus status;

    public ReconciliationAudit(
            String code,
            String title,
            String ledgerCode,
            int quantity,
            double threshold,
            double fxRate,
            int startsAt,
            String ownerId,
            int batchSize,
            boolean archived,
            double ceiling,
            ReconciliationAuditStatus status) {
        this.code = code;
        this.title = title;
        this.ledgerCode = ledgerCode;
        this.quantity = quantity;
        this.threshold = threshold;
        this.fxRate = fxRate;
        this.startsAt = startsAt;
        this.ownerId = ownerId;
        this.batchSize = batchSize;
        this.archived = archived;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getCeiling() {
        return ceiling;
    }

    public ReconciliationAuditStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationAuditStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ReconciliationAuditStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ReconciliationAuditStatus.VALIDATED || next == ReconciliationAuditStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ReconciliationAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "reconciliation audit", code);
    }

    public double projectedTotal() {
        return Math.round((fxRate - (double) batchSize) * 100.0) / 100.0;
    }

    public ReconciliationAudit copy() {
        return new ReconciliationAudit(
                code,
                title,
                ledgerCode,
                quantity,
                threshold,
                fxRate,
                startsAt,
                ownerId,
                batchSize,
                archived,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
