package com.acme.finance.leasing.lease.agreement;

import com.acme.finance.kit.text.Text;

/** A lease allocation as the lease team keeps it. */
public final class LeaseAllocation {
    private final String code;
    private final String label;
    private final String externalRef;
    private final String phone;
    private final double approvalLimit;
    private final int durationMinutes;
    private LeaseAllocationStatus status;

    public LeaseAllocation(
            String code,
            String label,
            String externalRef,
            String phone,
            double approvalLimit,
            int durationMinutes,
            LeaseAllocationStatus status) {
        this.code = code;
        this.label = label;
        this.externalRef = externalRef;
        this.phone = phone;
        this.approvalLimit = approvalLimit;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getPhone() {
        return phone;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public LeaseAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseAllocationStatus status) {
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

    public boolean canMoveTo(LeaseAllocationStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == LeaseAllocationStatus.REJECTED;
            }
            case APPROVED -> {
                return next == LeaseAllocationStatus.REJECTED || next == LeaseAllocationStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == LeaseAllocationStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(LeaseAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedVolume() {
        return Math.round(((double) durationMinutes - approvalLimit) * 100.0) / 100.0;
    }

    public LeaseAllocation copy() {
        return new LeaseAllocation(code, label, externalRef, phone, approvalLimit, durationMinutes, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
