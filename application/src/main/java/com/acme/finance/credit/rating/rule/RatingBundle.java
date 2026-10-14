package com.acme.finance.credit.rating.rule;

import com.acme.finance.kit.text.Text;

/** The record of a rating bundle and its current status. */
public final class RatingBundle {
    private String code;
    private String name;
    private final boolean approved;
    private final int limit;
    private final String fiscalPeriod;
    private final int retries;
    private final double threshold;
    private final double exposure;
    private final double approvalLimit;
    private int createdAt;
    private int version;
    private RatingBundleStatus status;

    public RatingBundle(
            String code,
            String name,
            boolean approved,
            int limit,
            String fiscalPeriod,
            int retries,
            double threshold,
            double exposure,
            double approvalLimit,
            int createdAt,
            int version,
            RatingBundleStatus status) {
        this.code = code;
        this.name = name;
        this.approved = approved;
        this.limit = limit;
        this.fiscalPeriod = fiscalPeriod;
        this.retries = retries;
        this.threshold = threshold;
        this.exposure = exposure;
        this.approvalLimit = approvalLimit;
        this.createdAt = createdAt;
        this.version = version;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getLimit() {
        return limit;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getRetries() {
        return retries;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getExposure() {
        return exposure;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public RatingBundleStatus getStatus() {
        return status;
    }

    public void setStatus(RatingBundleStatus status) {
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

    public boolean canMoveTo(RatingBundleStatus next) {
        switch (status) {
            case CREATED -> {
                return next == RatingBundleStatus.PUBLISHED || next == RatingBundleStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == RatingBundleStatus.PUBLISHED;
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

    public void moveTo(RatingBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double netExposure() {
        return Math.round(((double) createdAt + (double) retries) * 100.0) / 100.0;
    }

    public RatingBundle copy() {
        return new RatingBundle(
                code,
                name,
                approved,
                limit,
                fiscalPeriod,
                retries,
                threshold,
                exposure,
                approvalLimit,
                createdAt,
                version,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
