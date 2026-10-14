package com.acme.finance.credit.creditline.segment;

import com.acme.finance.kit.text.Text;

/** The record of a credit line ledger and its current status. */
public final class CreditLineLedger {
    private String code;
    private final String name;
    private String reviewer;
    private int expiresAt;
    private final boolean pinned;
    private final boolean active;
    private CreditLineLedgerStatus status;

    public CreditLineLedger(
            String code,
            String name,
            String reviewer,
            int expiresAt,
            boolean pinned,
            boolean active,
            CreditLineLedgerStatus status) {
        this.code = code;
        this.name = name;
        this.reviewer = reviewer;
        this.expiresAt = expiresAt;
        this.pinned = pinned;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public boolean isPinned() {
        return pinned;
    }

    public boolean isActive() {
        return active;
    }

    public CreditLineLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineLedgerStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CreditLineLedgerStatus next) {
        switch (status) {
            case NEW -> {
                return next == CreditLineLedgerStatus.DONE;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == CreditLineLedgerStatus.DONE || next == CreditLineLedgerStatus.FAILED;
            }
            case DONE -> {
                return next == CreditLineLedgerStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(CreditLineLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double measuredValue() {
        return (double) expiresAt;
    }

    public CreditLineLedger copy() {
        return new CreditLineLedger(code, name, reviewer, expiresAt, pinned, active, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
