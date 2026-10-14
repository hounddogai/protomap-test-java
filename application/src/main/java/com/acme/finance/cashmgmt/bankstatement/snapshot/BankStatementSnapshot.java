package com.acme.finance.cashmgmt.bankstatement.snapshot;

import com.acme.finance.kit.text.Text;

/** One bank statement snapshot, with what the planners need to act on it. */
public final class BankStatementSnapshot {
    private String code;
    private String title;
    private final double taxRate;
    private int priority;
    private String entityCode;
    private int expiresAt;
    private BankStatementSnapshotStatus status;

    public BankStatementSnapshot(
            String code,
            String title,
            double taxRate,
            int priority,
            String entityCode,
            int expiresAt,
            BankStatementSnapshotStatus status) {
        this.code = code;
        this.title = title;
        this.taxRate = taxRate;
        this.priority = priority;
        this.entityCode = entityCode;
        this.expiresAt = expiresAt;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public BankStatementSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BankStatementSnapshotStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BankStatementSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedLoad() {
        return Math.round(((double) priority + (double) expiresAt) * 100.0) / 100.0;
    }

    public BankStatementSnapshot copy() {
        return new BankStatementSnapshot(code, title, taxRate, priority, entityCode, expiresAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
