package com.acme.finance.cashmgmt.bankstatement.rollup;

import com.acme.finance.kit.text.Text;

/** A bank statement rollup. Its code is unique within a tenant. */
public final class BankStatementRollup {
    private String code;
    private String label;
    private String description;
    private final String category;
    private int createdAt;
    private final String externalRef;
    private int updatedAt;
    private final String invoiceRef;
    private BankStatementRollupStatus status;

    public BankStatementRollup(
            String code,
            String label,
            String description,
            String category,
            int createdAt,
            String externalRef,
            int updatedAt,
            String invoiceRef,
            BankStatementRollupStatus status) {
        this.code = code;
        this.label = label;
        this.description = description;
        this.category = category;
        this.createdAt = createdAt;
        this.externalRef = externalRef;
        this.updatedAt = updatedAt;
        this.invoiceRef = invoiceRef;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public BankStatementRollupStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementRollupStatus status) {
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

    public boolean canMoveTo(BankStatementRollupStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == BankStatementRollupStatus.RUNNING || next == BankStatementRollupStatus.DONE;
            }
            case RUNNING -> {
                return next == BankStatementRollupStatus.FAILED;
            }
            case DONE -> {
                return next == BankStatementRollupStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(BankStatementRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "bank statement rollup", code);
    }

    public double effectiveVolume() {
        return Math.round(((double) updatedAt - (double) createdAt) * 100.0) / 100.0;
    }

    public BankStatementRollup copy() {
        return new BankStatementRollup(
                code,
                label,
                description,
                category,
                createdAt,
                externalRef,
                updatedAt,
                invoiceRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
