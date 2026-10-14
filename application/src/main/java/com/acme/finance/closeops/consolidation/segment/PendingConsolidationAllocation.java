package com.acme.finance.closeops.consolidation.segment;

import com.acme.finance.kit.text.Text;

/** The record of a pending consolidation allocation and its current status. */
public final class PendingConsolidationAllocation {
    private String code;
    private final String label;
    private int createdAt;
    private int revision;
    private String costCenter;
    private double rate;
    private PendingConsolidationAllocationStatus status;

    public PendingConsolidationAllocation(
            String code,
            String label,
            int createdAt,
            int revision,
            String costCenter,
            double rate,
            PendingConsolidationAllocationStatus status) {
        this.code = code;
        this.label = label;
        this.createdAt = createdAt;
        this.revision = revision;
        this.costCenter = costCenter;
        this.rate = rate;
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

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public PendingConsolidationAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(PendingConsolidationAllocationStatus status) {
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

    public boolean canMoveTo(PendingConsolidationAllocationStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == PendingConsolidationAllocationStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PendingConsolidationAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending consolidation allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netTotal() {
        return Math.round(rate * (double) createdAt * 100.0) / 100.0;
    }

    public PendingConsolidationAllocation copy() {
        return new PendingConsolidationAllocation(code, label, createdAt, revision, costCenter, rate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
