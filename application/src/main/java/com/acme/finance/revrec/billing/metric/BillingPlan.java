package com.acme.finance.revrec.billing.metric;

import com.acme.finance.kit.text.Text;

/** One billing plan, with what the planners need to act on it. */
public final class BillingPlan {
    private final String code;
    private final String label;
    private final int limit;
    private final String notes;
    private final String counterparty;
    private int createdAt;
    private final double ceiling;
    private final String currency;
    private final String ownerId;
    private BillingPlanStatus status;

    public BillingPlan(
            String code,
            String label,
            int limit,
            String notes,
            String counterparty,
            int createdAt,
            double ceiling,
            String currency,
            String ownerId,
            BillingPlanStatus status) {
        this.code = code;
        this.label = label;
        this.limit = limit;
        this.notes = notes;
        this.counterparty = counterparty;
        this.createdAt = createdAt;
        this.ceiling = ceiling;
        this.currency = currency;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getLimit() {
        return limit;
    }

    public String getNotes() {
        return notes;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getCurrency() {
        return currency;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public BillingPlanStatus getStatus() {
        return status;
    }

    public void setStatus(BillingPlanStatus status) {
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

    public boolean canMoveTo(BillingPlanStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == BillingPlanStatus.GRANTED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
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

    public void moveTo(BillingPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "billing plan", code);
    }

    public double netTotal() {
        return Math.round(((double) limit - (double) createdAt) * 100.0) / 100.0;
    }

    public BillingPlan copy() {
        return new BillingPlan(code, label, limit, notes, counterparty, createdAt, ceiling, currency, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
