package com.acme.finance.cashmgmt.bankstatement.entry;

import com.acme.finance.kit.text.Text;

/** A bank statement template. Its code is unique within a tenant. */
public final class BankStatementTemplate {
    private String code;
    private final String name;
    private final String description;
    private final int batchSize;
    private String costCenter;
    private final double amount;
    private int expiresAt;
    private final double cost;
    private BankStatementTemplateStatus status;

    public BankStatementTemplate(
            String code,
            String name,
            String description,
            int batchSize,
            String costCenter,
            double amount,
            int expiresAt,
            double cost,
            BankStatementTemplateStatus status) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.batchSize = batchSize;
        this.costCenter = costCenter;
        this.amount = amount;
        this.expiresAt = expiresAt;
        this.cost = cost;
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

    public String getDescription() {
        return description;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public double getAmount() {
        return amount;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getCost() {
        return cost;
    }

    public BankStatementTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementTemplateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BankStatementTemplateStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == BankStatementTemplateStatus.REVOKED || next == BankStatementTemplateStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BankStatementTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedExposure() {
        return Math.round((double) expiresAt * amount * 100.0) / 100.0;
    }

    public BankStatementTemplate copy() {
        return new BankStatementTemplate(
                code,
                name,
                description,
                batchSize,
                costCenter,
                amount,
                expiresAt,
                cost,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
