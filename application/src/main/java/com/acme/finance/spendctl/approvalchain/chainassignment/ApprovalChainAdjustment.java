package com.acme.finance.spendctl.approvalchain.chainassignment;

import com.acme.finance.kit.text.Text;

/** A approval chain adjustment. Its code is unique within a tenant. */
public final class ApprovalChainAdjustment {
    private String code;
    private final String title;
    private String costCenter;
    private String externalRef;
    private final String source;
    private final int windowDays;
    private int revision;
    private final double discount;
    private double fxRate;
    private final double score;
    private ApprovalChainAdjustmentStatus status;

    public ApprovalChainAdjustment(
            String code,
            String title,
            String costCenter,
            String externalRef,
            String source,
            int windowDays,
            int revision,
            double discount,
            double fxRate,
            double score,
            ApprovalChainAdjustmentStatus status) {
        this.code = code;
        this.title = title;
        this.costCenter = costCenter;
        this.externalRef = externalRef;
        this.source = source;
        this.windowDays = windowDays;
        this.revision = revision;
        this.discount = discount;
        this.fxRate = fxRate;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public String getSource() {
        return source;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getDiscount() {
        return discount;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public double getScore() {
        return score;
    }

    public ApprovalChainAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainAdjustmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ApprovalChainAdjustmentStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == ApprovalChainAdjustmentStatus.COMPLETED || next == ApprovalChainAdjustmentStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == ApprovalChainAdjustmentStatus.COMPLETED || next == ApprovalChainAdjustmentStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == ApprovalChainAdjustmentStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ApprovalChainAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "approval chain adjustment", code);
    }

    public double netVolume() {
        return Math.round((discount - fxRate) * 100.0) / 100.0;
    }

    public ApprovalChainAdjustment copy() {
        return new ApprovalChainAdjustment(
                code,
                title,
                costCenter,
                externalRef,
                source,
                windowDays,
                revision,
                discount,
                fxRate,
                score,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
