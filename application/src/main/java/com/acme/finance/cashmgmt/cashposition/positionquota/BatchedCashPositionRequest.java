package com.acme.finance.cashmgmt.cashposition.positionquota;

import com.acme.finance.kit.text.Text;

/** A batched cash position request as the cash position team keeps it. */
public final class BatchedCashPositionRequest {
    private final String code;
    private final String name;
    private final String ledgerCode;
    private int expiresAt;
    private final boolean visible;
    private final int valueDate;
    private int version;
    private final String currency;
    private BatchedCashPositionRequestStatus status;

    public BatchedCashPositionRequest(
            String code,
            String name,
            String ledgerCode,
            int expiresAt,
            boolean visible,
            int valueDate,
            int version,
            String currency,
            BatchedCashPositionRequestStatus status) {
        this.code = code;
        this.name = name;
        this.ledgerCode = ledgerCode;
        this.expiresAt = expiresAt;
        this.visible = visible;
        this.valueDate = valueDate;
        this.version = version;
        this.currency = currency;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getCurrency() {
        return currency;
    }

    public BatchedCashPositionRequestStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedCashPositionRequestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedCashPositionRequestStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == BatchedCashPositionRequestStatus.SCHEDULED || next == BatchedCashPositionRequestStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                return next == BatchedCashPositionRequestStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                return next == BatchedCashPositionRequestStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == BatchedCashPositionRequestStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(BatchedCashPositionRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched cash position request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double netLoad() {
        return Math.round(((double) valueDate - (double) version) * 100.0) / 100.0;
    }

    public BatchedCashPositionRequest copy() {
        return new BatchedCashPositionRequest(
                code,
                name,
                ledgerCode,
                expiresAt,
                visible,
                valueDate,
                version,
                currency,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
