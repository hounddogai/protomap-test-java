package com.acme.finance.revrec.billing.billingdigest;

import com.acme.finance.kit.text.Text;

/** A billing audit. Its code is unique within a tenant. */
public final class BillingAudit {
    private final String code;
    private final String name;
    private final double budget;
    private final String entityCode;
    private int updatedAt;
    private final int expiresAt;
    private final String label;
    private final int endsAt;
    private final String description;
    private BillingAuditStatus status;

    public BillingAudit(
            String code,
            String name,
            double budget,
            String entityCode,
            int updatedAt,
            int expiresAt,
            String label,
            int endsAt,
            String description,
            BillingAuditStatus status) {
        this.code = code;
        this.name = name;
        this.budget = budget;
        this.entityCode = entityCode;
        this.updatedAt = updatedAt;
        this.expiresAt = expiresAt;
        this.label = label;
        this.endsAt = endsAt;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getBudget() {
        return budget;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public String getLabel() {
        return label;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public String getDescription() {
        return description;
    }

    public BillingAuditStatus getStatus() {
        return status;
    }

    public void setStatus(BillingAuditStatus status) {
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

    public boolean canMoveTo(BillingAuditStatus next) {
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
                return next == BillingAuditStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == BillingAuditStatus.SUSPENDED || next == BillingAuditStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BillingAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, name);
    }

    public double adjustedVolume() {
        return Math.round(((double) expiresAt - (double) updatedAt) * 100.0) / 100.0;
    }

    public BillingAudit copy() {
        return new BillingAudit(
                code,
                name,
                budget,
                entityCode,
                updatedAt,
                expiresAt,
                label,
                endsAt,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
