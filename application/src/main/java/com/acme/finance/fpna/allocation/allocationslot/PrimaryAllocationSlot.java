package com.acme.finance.fpna.allocation.allocationslot;

import com.acme.finance.kit.text.Text;

/** A primary allocation slot as the allocation team keeps it. */
public final class PrimaryAllocationSlot {
    private final String code;
    private final String title;
    private int revision;
    private final double rate;
    private String reviewer;
    private final double margin;
    private String entityCode;
    private final double approvalLimit;
    private final double principal;
    private PrimaryAllocationSlotStatus status;

    public PrimaryAllocationSlot(
            String code,
            String title,
            int revision,
            double rate,
            String reviewer,
            double margin,
            String entityCode,
            double approvalLimit,
            double principal,
            PrimaryAllocationSlotStatus status) {
        this.code = code;
        this.title = title;
        this.revision = revision;
        this.rate = rate;
        this.reviewer = reviewer;
        this.margin = margin;
        this.entityCode = entityCode;
        this.approvalLimit = approvalLimit;
        this.principal = principal;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getRate() {
        return rate;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public double getMargin() {
        return margin;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getPrincipal() {
        return principal;
    }

    public PrimaryAllocationSlotStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryAllocationSlotStatus status) {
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

    public boolean canMoveTo(PrimaryAllocationSlotStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == PrimaryAllocationSlotStatus.REJECTED || next == PrimaryAllocationSlotStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == PrimaryAllocationSlotStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(PrimaryAllocationSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary allocation slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double projectedLoad() {
        return Math.round((approvalLimit + rate) * 100.0) / 100.0;
    }

    public PrimaryAllocationSlot copy() {
        return new PrimaryAllocationSlot(
                code,
                title,
                revision,
                rate,
                reviewer,
                margin,
                entityCode,
                approvalLimit,
                principal,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
