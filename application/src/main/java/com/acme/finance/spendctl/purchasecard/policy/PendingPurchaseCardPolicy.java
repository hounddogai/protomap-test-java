package com.acme.finance.spendctl.purchasecard.policy;

import com.acme.finance.kit.text.Text;

/** A pending purchase card policy. Its code is unique within a tenant. */
public final class PendingPurchaseCardPolicy {
    private String code;
    private String label;
    private final String costCenter;
    private final String externalRef;
    private int createdAt;
    private int durationMinutes;
    private PendingPurchaseCardPolicyStatus status;

    public PendingPurchaseCardPolicy(
            String code,
            String label,
            String costCenter,
            String externalRef,
            int createdAt,
            int durationMinutes,
            PendingPurchaseCardPolicyStatus status) {
        this.code = code;
        this.label = label;
        this.costCenter = costCenter;
        this.externalRef = externalRef;
        this.createdAt = createdAt;
        this.durationMinutes = durationMinutes;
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

    public String getCostCenter() {
        return costCenter;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public PendingPurchaseCardPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(PendingPurchaseCardPolicyStatus status) {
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

    public boolean canMoveTo(PendingPurchaseCardPolicyStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == PendingPurchaseCardPolicyStatus.REJECTED || next == PendingPurchaseCardPolicyStatus.WITHDRAWN;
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

    public void moveTo(PendingPurchaseCardPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending purchase card policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netExposure() {
        return Math.round(((double) durationMinutes + (double) createdAt) * 100.0) / 100.0;
    }

    public PendingPurchaseCardPolicy copy() {
        return new PendingPurchaseCardPolicy(code, label, costCenter, externalRef, createdAt, durationMinutes, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
