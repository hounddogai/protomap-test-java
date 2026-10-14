package com.acme.finance.leasing.rightofuse.tier;

import com.acme.finance.kit.text.Text;

/** A right of use request as the right of use team keeps it. */
public final class RightOfUseRequest {
    private final String code;
    private final String name;
    private final boolean archived;
    private final double taxRate;
    private final double floorValue;
    private final double approvalLimit;
    private final int quantity;
    private final double score;
    private RightOfUseRequestStatus status;

    public RightOfUseRequest(
            String code,
            String name,
            boolean archived,
            double taxRate,
            double floorValue,
            double approvalLimit,
            int quantity,
            double score,
            RightOfUseRequestStatus status) {
        this.code = code;
        this.name = name;
        this.archived = archived;
        this.taxRate = taxRate;
        this.floorValue = floorValue;
        this.approvalLimit = approvalLimit;
        this.quantity = quantity;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getScore() {
        return score;
    }

    public RightOfUseRequestStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseRequestStatus status) {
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

    public boolean canMoveTo(RightOfUseRequestStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == RightOfUseRequestStatus.REJECTED || next == RightOfUseRequestStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == RightOfUseRequestStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(RightOfUseRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double weightedTotal() {
        return Math.round((floorValue - score) * 100.0) / 100.0;
    }

    public RightOfUseRequest copy() {
        return new RightOfUseRequest(code, name, archived, taxRate, floorValue, approvalLimit, quantity, score, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
