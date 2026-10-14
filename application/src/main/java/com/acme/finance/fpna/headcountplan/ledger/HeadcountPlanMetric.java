package com.acme.finance.fpna.headcountplan.ledger;

import com.acme.finance.kit.text.Text;

/** A headcount plan metric. Its code is unique within a tenant. */
public final class HeadcountPlanMetric {
    private String code;
    private final String title;
    private final int attempts;
    private final boolean approved;
    private final String phone;
    private final double principal;
    private double approvalLimit;
    private final String fiscalPeriod;
    private int quantity;
    private final boolean visible;
    private HeadcountPlanMetricStatus status;

    public HeadcountPlanMetric(
            String code,
            String title,
            int attempts,
            boolean approved,
            String phone,
            double principal,
            double approvalLimit,
            String fiscalPeriod,
            int quantity,
            boolean visible,
            HeadcountPlanMetricStatus status) {
        this.code = code;
        this.title = title;
        this.attempts = attempts;
        this.approved = approved;
        this.phone = phone;
        this.principal = principal;
        this.approvalLimit = approvalLimit;
        this.fiscalPeriod = fiscalPeriod;
        this.quantity = quantity;
        this.visible = visible;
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

    public int getAttempts() {
        return attempts;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getPhone() {
        return phone;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public boolean isVisible() {
        return visible;
    }

    public HeadcountPlanMetricStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanMetricStatus status) {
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

    public boolean canMoveTo(HeadcountPlanMetricStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == HeadcountPlanMetricStatus.COMPLETED || next == HeadcountPlanMetricStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == HeadcountPlanMetricStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(HeadcountPlanMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double netTotal() {
        return Math.round(((double) attempts + principal) * 100.0) / 100.0;
    }

    public HeadcountPlanMetric copy() {
        return new HeadcountPlanMetric(
                code,
                title,
                attempts,
                approved,
                phone,
                principal,
                approvalLimit,
                fiscalPeriod,
                quantity,
                visible,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
