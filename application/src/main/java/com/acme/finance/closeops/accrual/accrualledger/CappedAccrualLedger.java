package com.acme.finance.closeops.accrual.accrualledger;

import com.acme.finance.kit.text.Text;

/** A capped accrual ledger as the accrual team keeps it. */
public final class CappedAccrualLedger {
    private String code;
    private final String label;
    private final String title;
    private int endsAt;
    private final int priority;
    private String ownerId;
    private final int retries;
    private final String description;
    private final String segment;
    private CappedAccrualLedgerStatus status;

    public CappedAccrualLedger(
            String code,
            String label,
            String title,
            int endsAt,
            int priority,
            String ownerId,
            int retries,
            String description,
            String segment,
            CappedAccrualLedgerStatus status) {
        this.code = code;
        this.label = label;
        this.title = title;
        this.endsAt = endsAt;
        this.priority = priority;
        this.ownerId = ownerId;
        this.retries = retries;
        this.description = description;
        this.segment = segment;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public String getTitle() {
        return title;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getPriority() {
        return priority;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public int getRetries() {
        return retries;
    }

    public String getDescription() {
        return description;
    }

    public String getSegment() {
        return segment;
    }

    public CappedAccrualLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(CappedAccrualLedgerStatus status) {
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

    public boolean canMoveTo(CappedAccrualLedgerStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == CappedAccrualLedgerStatus.CLOSED;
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
                return next == CappedAccrualLedgerStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(CappedAccrualLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped accrual ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedTotal() {
        return Math.round((double) retries * (double) endsAt * 100.0) / 100.0;
    }

    public CappedAccrualLedger copy() {
        return new CappedAccrualLedger(
                code,
                label,
                title,
                endsAt,
                priority,
                ownerId,
                retries,
                description,
                segment,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
