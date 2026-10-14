package com.acme.finance.leasing.rightofuse.checkpoint;

import com.acme.finance.kit.text.Text;

/** A pending right of use allocation. Its code is unique within a tenant. */
public final class PendingRightOfUseAllocation {
    private final String code;
    private String title;
    private final int quantity;
    private final String costCenter;
    private double ceiling;
    private double ratio;
    private PendingRightOfUseAllocationStatus status;

    public PendingRightOfUseAllocation(
            String code,
            String title,
            int quantity,
            String costCenter,
            double ceiling,
            double ratio,
            PendingRightOfUseAllocationStatus status) {
        this.code = code;
        this.title = title;
        this.quantity = quantity;
        this.costCenter = costCenter;
        this.ceiling = ceiling;
        this.ratio = ratio;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public PendingRightOfUseAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(PendingRightOfUseAllocationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PendingRightOfUseAllocationStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PendingRightOfUseAllocationStatus.READY || next == PendingRightOfUseAllocationStatus.DRAINING;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == PendingRightOfUseAllocationStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PendingRightOfUseAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending right of use allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double adjustedExposure() {
        return Math.round(((double) quantity - ceiling) * 100.0) / 100.0;
    }

    public PendingRightOfUseAllocation copy() {
        return new PendingRightOfUseAllocation(code, title, quantity, costCenter, ceiling, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
