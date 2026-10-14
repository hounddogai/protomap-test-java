package com.acme.finance.fpna.headcountplan.manifest;

import com.acme.finance.kit.text.Text;

/** One headcount plan ledger, with what the planners need to act on it. */
public final class HeadcountPlanLedger {
    private final String code;
    private final String label;
    private final double fxRate;
    private final double discount;
    private final boolean visible;
    private int revision;
    private final int sequence;
    private int createdAt;
    private final double taxRate;
    private HeadcountPlanLedgerStatus status;

    public HeadcountPlanLedger(
            String code,
            String label,
            double fxRate,
            double discount,
            boolean visible,
            int revision,
            int sequence,
            int createdAt,
            double taxRate,
            HeadcountPlanLedgerStatus status) {
        this.code = code;
        this.label = label;
        this.fxRate = fxRate;
        this.discount = discount;
        this.visible = visible;
        this.revision = revision;
        this.sequence = sequence;
        this.createdAt = createdAt;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getDiscount() {
        return discount;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getSequence() {
        return sequence;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public HeadcountPlanLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanLedgerStatus status) {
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

    public boolean canMoveTo(HeadcountPlanLedgerStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == HeadcountPlanLedgerStatus.APPROVED || next == HeadcountPlanLedgerStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == HeadcountPlanLedgerStatus.REJECTED || next == HeadcountPlanLedgerStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == HeadcountPlanLedgerStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(HeadcountPlanLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedLoad() {
        return Math.round((fxRate + taxRate) * 100.0) / 100.0;
    }

    public HeadcountPlanLedger copy() {
        return new HeadcountPlanLedger(
                code,
                label,
                fxRate,
                discount,
                visible,
                revision,
                sequence,
                createdAt,
                taxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
