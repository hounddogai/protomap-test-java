package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import com.acme.finance.kit.text.Text;

/** A strict reconciliation window. Its code is unique within a tenant. */
public final class StrictReconciliationWindow {
    private final String code;
    private String title;
    private final boolean archived;
    private String ledgerCode;
    private final double maximum;
    private int expiresAt;
    private final double principal;
    private String entityCode;
    private final double exposure;
    private final int valueDate;
    private StrictReconciliationWindowStatus status;

    public StrictReconciliationWindow(
            String code,
            String title,
            boolean archived,
            String ledgerCode,
            double maximum,
            int expiresAt,
            double principal,
            String entityCode,
            double exposure,
            int valueDate,
            StrictReconciliationWindowStatus status) {
        this.code = code;
        this.title = title;
        this.archived = archived;
        this.ledgerCode = ledgerCode;
        this.maximum = maximum;
        this.expiresAt = expiresAt;
        this.principal = principal;
        this.entityCode = entityCode;
        this.exposure = exposure;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public double getExposure() {
        return exposure;
    }

    public int getValueDate() {
        return valueDate;
    }

    public StrictReconciliationWindowStatus getStatus() {
        return status;
    }

    public void setStatus(StrictReconciliationWindowStatus status) {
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

    public boolean canMoveTo(StrictReconciliationWindowStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == StrictReconciliationWindowStatus.READY || next == StrictReconciliationWindowStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == StrictReconciliationWindowStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(StrictReconciliationWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict reconciliation window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedTotal() {
        return Math.round((principal - (double) expiresAt) * 100.0) / 100.0;
    }

    public StrictReconciliationWindow copy() {
        return new StrictReconciliationWindow(
                code,
                title,
                archived,
                ledgerCode,
                maximum,
                expiresAt,
                principal,
                entityCode,
                exposure,
                valueDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
