package com.acme.finance.revrec.billing.checkpoint;

import com.acme.finance.kit.text.Text;

/** One billing checkpoint, with what the planners need to act on it. */
public final class BillingCheckpoint {
    private final String code;
    private final String label;
    private final String entityCode;
    private final String externalRef;
    private final double principal;
    private final String counterparty;
    private final double amount;
    private final int durationMinutes;
    private final boolean active;
    private int createdAt;
    private BillingCheckpointStatus status;

    public BillingCheckpoint(
            String code,
            String label,
            String entityCode,
            String externalRef,
            double principal,
            String counterparty,
            double amount,
            int durationMinutes,
            boolean active,
            int createdAt,
            BillingCheckpointStatus status) {
        this.code = code;
        this.label = label;
        this.entityCode = entityCode;
        this.externalRef = externalRef;
        this.principal = principal;
        this.counterparty = counterparty;
        this.amount = amount;
        this.durationMinutes = durationMinutes;
        this.active = active;
        this.createdAt = createdAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getAmount() {
        return amount;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public boolean isActive() {
        return active;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public BillingCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(BillingCheckpointStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BillingCheckpointStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == BillingCheckpointStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BillingCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedExposure() {
        return Math.round(((double) durationMinutes + (double) createdAt) * 100.0) / 100.0;
    }

    public BillingCheckpoint copy() {
        return new BillingCheckpoint(
                code,
                label,
                entityCode,
                externalRef,
                principal,
                counterparty,
                amount,
                durationMinutes,
                active,
                createdAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
