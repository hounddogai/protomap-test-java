package com.acme.finance.revrec.deferral.adjustment;

import com.acme.finance.kit.text.Text;

/** One rolling deferral adjustment, with what the planners need to act on it. */
public final class RollingDeferralAdjustment {
    private final String code;
    private String label;
    private final double ratio;
    private String costCenter;
    private String invoiceRef;
    private final String name;
    private final double cost;
    private RollingDeferralAdjustmentStatus status;

    public RollingDeferralAdjustment(
            String code,
            String label,
            double ratio,
            String costCenter,
            String invoiceRef,
            String name,
            double cost,
            RollingDeferralAdjustmentStatus status) {
        this.code = code;
        this.label = label;
        this.ratio = ratio;
        this.costCenter = costCenter;
        this.invoiceRef = invoiceRef;
        this.name = name;
        this.cost = cost;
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

    public double getRatio() {
        return ratio;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public String getName() {
        return name;
    }

    public double getCost() {
        return cost;
    }

    public RollingDeferralAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(RollingDeferralAdjustmentStatus status) {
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

    public boolean canMoveTo(RollingDeferralAdjustmentStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == RollingDeferralAdjustmentStatus.IN_PROGRESS || next == RollingDeferralAdjustmentStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingDeferralAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling deferral adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double weightedLoad() {
        return Math.round((cost - ratio) * 100.0) / 100.0;
    }

    public RollingDeferralAdjustment copy() {
        return new RollingDeferralAdjustment(code, label, ratio, costCenter, invoiceRef, name, cost, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
