package com.acme.finance.fpna.headcountplan.claim;

import com.acme.finance.kit.text.Text;

/** A primary headcount plan estimate. Its code is unique within a tenant. */
public final class PrimaryHeadcountPlanEstimate {
    private String code;
    private final String title;
    private double cost;
    private final String timezone;
    private int expiresAt;
    private int revision;
    private String counterparty;
    private final double approvalLimit;
    private final boolean visible;
    private final String unit;
    private final String category;
    private PrimaryHeadcountPlanEstimateStatus status;

    public PrimaryHeadcountPlanEstimate(
            String code,
            String title,
            double cost,
            String timezone,
            int expiresAt,
            int revision,
            String counterparty,
            double approvalLimit,
            boolean visible,
            String unit,
            String category,
            PrimaryHeadcountPlanEstimateStatus status) {
        this.code = code;
        this.title = title;
        this.cost = cost;
        this.timezone = timezone;
        this.expiresAt = expiresAt;
        this.revision = revision;
        this.counterparty = counterparty;
        this.approvalLimit = approvalLimit;
        this.visible = visible;
        this.unit = unit;
        this.category = category;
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

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getUnit() {
        return unit;
    }

    public String getCategory() {
        return category;
    }

    public PrimaryHeadcountPlanEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryHeadcountPlanEstimateStatus status) {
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

    public boolean canMoveTo(PrimaryHeadcountPlanEstimateStatus next) {
        switch (status) {
            case NEW -> {
                return next == PrimaryHeadcountPlanEstimateStatus.FAILED;
            }
            case QUEUED -> {
                return next == PrimaryHeadcountPlanEstimateStatus.DONE;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PrimaryHeadcountPlanEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary headcount plan estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "primary headcount plan estimate", code);
    }

    public double netLoad() {
        return Math.round(cost * (double) revision * 100.0) / 100.0;
    }

    public PrimaryHeadcountPlanEstimate copy() {
        return new PrimaryHeadcountPlanEstimate(
                code,
                title,
                cost,
                timezone,
                expiresAt,
                revision,
                counterparty,
                approvalLimit,
                visible,
                unit,
                category,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
