package com.acme.finance.leasing.rightofuse.plan;

import com.acme.finance.kit.text.Text;

/** A rolling right of use slot as the right of use team keeps it. */
public final class RollingRightOfUseSlot {
    private final String code;
    private final String label;
    private final boolean archived;
    private final String invoiceRef;
    private final double approvalLimit;
    private final double threshold;
    private final double ratio;
    private final double floorValue;
    private RollingRightOfUseSlotStatus status;

    public RollingRightOfUseSlot(
            String code,
            String label,
            boolean archived,
            String invoiceRef,
            double approvalLimit,
            double threshold,
            double ratio,
            double floorValue,
            RollingRightOfUseSlotStatus status) {
        this.code = code;
        this.label = label;
        this.archived = archived;
        this.invoiceRef = invoiceRef;
        this.approvalLimit = approvalLimit;
        this.threshold = threshold;
        this.ratio = ratio;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getRatio() {
        return ratio;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public RollingRightOfUseSlotStatus getStatus() {
        return status;
    }

    public void setStatus(RollingRightOfUseSlotStatus status) {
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

    public boolean canMoveTo(RollingRightOfUseSlotStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(RollingRightOfUseSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling right of use slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double projectedVolume() {
        return Math.round((approvalLimit - ratio) * 100.0) / 100.0;
    }

    public RollingRightOfUseSlot copy() {
        return new RollingRightOfUseSlot(
                code,
                label,
                archived,
                invoiceRef,
                approvalLimit,
                threshold,
                ratio,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
