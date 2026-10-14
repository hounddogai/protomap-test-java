package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import com.acme.finance.kit.text.Text;

/** A bank statement baseline. Its code is unique within a tenant. */
public final class BankStatementBaseline {
    private final String code;
    private final String label;
    private final double taxRate;
    private int updatedAt;
    private final int attempts;
    private final double floorValue;
    private final String reviewer;
    private int revision;
    private BankStatementBaselineStatus status;

    public BankStatementBaseline(
            String code,
            String label,
            double taxRate,
            int updatedAt,
            int attempts,
            double floorValue,
            String reviewer,
            int revision,
            BankStatementBaselineStatus status) {
        this.code = code;
        this.label = label;
        this.taxRate = taxRate;
        this.updatedAt = updatedAt;
        this.attempts = attempts;
        this.floorValue = floorValue;
        this.reviewer = reviewer;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public BankStatementBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementBaselineStatus status) {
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

    public boolean canMoveTo(BankStatementBaselineStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == BankStatementBaselineStatus.SUSPENDED || next == BankStatementBaselineStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == BankStatementBaselineStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(BankStatementBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double projectedTotal() {
        return Math.round(((double) revision - taxRate) * 100.0) / 100.0;
    }

    public BankStatementBaseline copy() {
        return new BankStatementBaseline(
                code,
                label,
                taxRate,
                updatedAt,
                attempts,
                floorValue,
                reviewer,
                revision,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
