package com.acme.finance.cashmgmt.pool.audit;

import com.acme.finance.kit.text.Text;

/** The record of a regional pool tier and its current status. */
public final class RegionalPoolTier {
    private final String code;
    private final String label;
    private final int durationMinutes;
    private final double cost;
    private final String notes;
    private final double taxRate;
    private final double approvalLimit;
    private final String phone;
    private final String ownerId;
    private RegionalPoolTierStatus status;

    public RegionalPoolTier(
            String code,
            String label,
            int durationMinutes,
            double cost,
            String notes,
            double taxRate,
            double approvalLimit,
            String phone,
            String ownerId,
            RegionalPoolTierStatus status) {
        this.code = code;
        this.label = label;
        this.durationMinutes = durationMinutes;
        this.cost = cost;
        this.notes = notes;
        this.taxRate = taxRate;
        this.approvalLimit = approvalLimit;
        this.phone = phone;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getCost() {
        return cost;
    }

    public String getNotes() {
        return notes;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getPhone() {
        return phone;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public RegionalPoolTierStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalPoolTierStatus status) {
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

    public boolean canMoveTo(RegionalPoolTierStatus next) {
        switch (status) {
            case NEW -> {
                return next == RegionalPoolTierStatus.RUNNING;
            }
            case QUEUED -> {
                return next == RegionalPoolTierStatus.FAILED;
            }
            case RUNNING -> {
                return next == RegionalPoolTierStatus.FAILED;
            }
            case DONE -> {
                return next == RegionalPoolTierStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(RegionalPoolTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional pool tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "regional pool tier", code);
    }

    public double weightedLoad() {
        return Math.round((cost + approvalLimit) * 100.0) / 100.0;
    }

    public RegionalPoolTier copy() {
        return new RegionalPoolTier(
                code,
                label,
                durationMinutes,
                cost,
                notes,
                taxRate,
                approvalLimit,
                phone,
                ownerId,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
