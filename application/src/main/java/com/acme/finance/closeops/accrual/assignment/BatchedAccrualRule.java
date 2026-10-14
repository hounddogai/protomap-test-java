package com.acme.finance.closeops.accrual.assignment;

import com.acme.finance.kit.text.Text;

/** One batched accrual rule, with what the planners need to act on it. */
public final class BatchedAccrualRule {
    private final String code;
    private final String name;
    private final boolean pinned;
    private final String entityCode;
    private final String ledgerCode;
    private int startsAt;
    private final int expiresAt;
    private final String externalRef;
    private final int attempts;
    private BatchedAccrualRuleStatus status;

    public BatchedAccrualRule(
            String code,
            String name,
            boolean pinned,
            String entityCode,
            String ledgerCode,
            int startsAt,
            int expiresAt,
            String externalRef,
            int attempts,
            BatchedAccrualRuleStatus status) {
        this.code = code;
        this.name = name;
        this.pinned = pinned;
        this.entityCode = entityCode;
        this.ledgerCode = ledgerCode;
        this.startsAt = startsAt;
        this.expiresAt = expiresAt;
        this.externalRef = externalRef;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getAttempts() {
        return attempts;
    }

    public BatchedAccrualRuleStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedAccrualRuleStatus status) {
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

    public boolean canMoveTo(BatchedAccrualRuleStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == BatchedAccrualRuleStatus.IN_PROGRESS || next == BatchedAccrualRuleStatus.COMPLETED;
            }
            case SCHEDULED -> {
                return next == BatchedAccrualRuleStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == BatchedAccrualRuleStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(BatchedAccrualRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched accrual rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "batched accrual rule", code);
    }

    public double netTotal() {
        return Math.round((double) attempts * (double) startsAt * 100.0) / 100.0;
    }

    public BatchedAccrualRule copy() {
        return new BatchedAccrualRule(
                code,
                name,
                pinned,
                entityCode,
                ledgerCode,
                startsAt,
                expiresAt,
                externalRef,
                attempts,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
