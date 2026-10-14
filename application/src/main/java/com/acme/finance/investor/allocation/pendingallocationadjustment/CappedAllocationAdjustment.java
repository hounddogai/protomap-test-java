package com.acme.finance.investor.allocation.pendingallocationadjustment;

import com.acme.finance.kit.text.Text;

/** A capped allocation adjustment. Its code is unique within a tenant. */
public final class CappedAllocationAdjustment {
    private final String code;
    private String label;
    private final int durationMinutes;
    private final int quantity;
    private double principal;
    private int sequence;
    private String glAccount;
    private final double approvalLimit;
    private CappedAllocationAdjustmentStatus status;

    public CappedAllocationAdjustment(
            String code,
            String label,
            int durationMinutes,
            int quantity,
            double principal,
            int sequence,
            String glAccount,
            double approvalLimit,
            CappedAllocationAdjustmentStatus status) {
        this.code = code;
        this.label = label;
        this.durationMinutes = durationMinutes;
        this.quantity = quantity;
        this.principal = principal;
        this.sequence = sequence;
        this.glAccount = glAccount;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public CappedAllocationAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(CappedAllocationAdjustmentStatus status) {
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

    public boolean canMoveTo(CappedAllocationAdjustmentStatus next) {
        switch (status) {
            case CREATED -> {
                return next == CappedAllocationAdjustmentStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CappedAllocationAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped allocation adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double adjustedLoad() {
        return Math.round(principal * (double) sequence * 100.0) / 100.0;
    }

    public CappedAllocationAdjustment copy() {
        return new CappedAllocationAdjustment(
                code,
                label,
                durationMinutes,
                quantity,
                principal,
                sequence,
                glAccount,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
