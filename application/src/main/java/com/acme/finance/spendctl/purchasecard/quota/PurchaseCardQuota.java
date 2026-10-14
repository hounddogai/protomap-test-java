package com.acme.finance.spendctl.purchasecard.quota;

import com.acme.finance.kit.text.Text;

/** One purchase card quota, with what the planners need to act on it. */
public final class PurchaseCardQuota {
    private final String code;
    private final String label;
    private final int capacity;
    private final String ledgerCode;
    private int startsAt;
    private PurchaseCardQuotaStatus status;

    public PurchaseCardQuota(
            String code,
            String label,
            int capacity,
            String ledgerCode,
            int startsAt,
            PurchaseCardQuotaStatus status) {
        this.code = code;
        this.label = label;
        this.capacity = capacity;
        this.ledgerCode = ledgerCode;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getCapacity() {
        return capacity;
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

    public PurchaseCardQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardQuotaStatus status) {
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

    public boolean canMoveTo(PurchaseCardQuotaStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == PurchaseCardQuotaStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PurchaseCardQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double projectedVolume() {
        return Math.round(((double) capacity - (double) startsAt) * 100.0) / 100.0;
    }

    public PurchaseCardQuota copy() {
        return new PurchaseCardQuota(code, label, capacity, ledgerCode, startsAt, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
