package com.acme.finance.cashmgmt.pool.template;

import com.acme.finance.kit.text.Text;

/** A pool agreement as the pool team keeps it. */
public final class PoolAgreement {
    private String code;
    private final String title;
    private String timezone;
    private final double approvalLimit;
    private String region;
    private double budget;
    private PoolAgreementStatus status;

    public PoolAgreement(
            String code,
            String title,
            String timezone,
            double approvalLimit,
            String region,
            double budget,
            PoolAgreementStatus status) {
        this.code = code;
        this.title = title;
        this.timezone = timezone;
        this.approvalLimit = approvalLimit;
        this.region = region;
        this.budget = budget;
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

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public PoolAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(PoolAgreementStatus status) {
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

    public boolean canMoveTo(PoolAgreementStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == PoolAgreementStatus.IN_PROGRESS || next == PoolAgreementStatus.COMPLETED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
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

    public void moveTo(PoolAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double projectedLoad() {
        return Math.round((approvalLimit + budget) * 100.0) / 100.0;
    }

    public PoolAgreement copy() {
        return new PoolAgreement(code, title, timezone, approvalLimit, region, budget, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
