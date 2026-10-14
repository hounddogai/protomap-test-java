package com.acme.finance.leasing.lease.threshold;

import com.acme.finance.kit.text.Text;

/** One lease quota, with what the planners need to act on it. */
public final class LeaseQuota {
    private String code;
    private String label;
    private final String region;
    private String category;
    private final double score;
    private LeaseQuotaStatus status;

    public LeaseQuota(
            String code,
            String label,
            String region,
            String category,
            double score,
            LeaseQuotaStatus status) {
        this.code = code;
        this.label = label;
        this.region = region;
        this.category = category;
        this.score = score;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public String getRegion() {
        return region;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getScore() {
        return score;
    }

    public LeaseQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseQuotaStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LeaseQuotaStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LeaseQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "lease quota", code);
    }

    public double measuredValue() {
        return score;
    }

    public LeaseQuota copy() {
        return new LeaseQuota(code, label, region, category, score, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
