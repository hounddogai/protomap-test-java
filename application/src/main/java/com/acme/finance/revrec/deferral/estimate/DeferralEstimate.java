package com.acme.finance.revrec.deferral.estimate;

import com.acme.finance.kit.text.Text;

/** One deferral estimate, with what the planners need to act on it. */
public final class DeferralEstimate {
    private String code;
    private String title;
    private int createdAt;
    private final double budget;
    private String costCenter;
    private int retries;
    private final String fiscalPeriod;
    private int version;
    private DeferralEstimateStatus status;

    public DeferralEstimate(
            String code,
            String title,
            int createdAt,
            double budget,
            String costCenter,
            int retries,
            String fiscalPeriod,
            int version,
            DeferralEstimateStatus status) {
        this.code = code;
        this.title = title;
        this.createdAt = createdAt;
        this.budget = budget;
        this.costCenter = costCenter;
        this.retries = retries;
        this.fiscalPeriod = fiscalPeriod;
        this.version = version;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getBudget() {
        return budget;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public DeferralEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralEstimateStatus status) {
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

    public boolean canMoveTo(DeferralEstimateStatus next) {
        switch (status) {
            case IDLE -> {
                return next == DeferralEstimateStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == DeferralEstimateStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(DeferralEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "deferral estimate", code);
    }

    public double projectedExposure() {
        return Math.round(((double) createdAt + (double) retries) * 100.0) / 100.0;
    }

    public DeferralEstimate copy() {
        return new DeferralEstimate(code, title, createdAt, budget, costCenter, retries, fiscalPeriod, version, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
