package com.acme.finance.cashmgmt.bankstatement.batch;

import com.acme.finance.kit.text.Text;

/** A bank statement batch. Its code is unique within a tenant. */
public final class BankStatementBatch {
    private final String code;
    private final String label;
    private final String ownerId;
    private final String glAccount;
    private final double cost;
    private final boolean approved;
    private final boolean visible;
    private final double amount;
    private BankStatementBatchStatus status;

    public BankStatementBatch(
            String code,
            String label,
            String ownerId,
            String glAccount,
            double cost,
            boolean approved,
            boolean visible,
            double amount,
            BankStatementBatchStatus status) {
        this.code = code;
        this.label = label;
        this.ownerId = ownerId;
        this.glAccount = glAccount;
        this.cost = cost;
        this.approved = approved;
        this.visible = visible;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getCost() {
        return cost;
    }

    public boolean isApproved() {
        return approved;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getAmount() {
        return amount;
    }

    public BankStatementBatchStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementBatchStatus status) {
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

    public boolean canMoveTo(BankStatementBatchStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == BankStatementBatchStatus.PUBLISHED || next == BankStatementBatchStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == BankStatementBatchStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(BankStatementBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "bank statement batch", code);
    }

    public double projectedVolume() {
        return Math.round((cost + amount) * 100.0) / 100.0;
    }

    public BankStatementBatch copy() {
        return new BankStatementBatch(code, label, ownerId, glAccount, cost, approved, visible, amount, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
