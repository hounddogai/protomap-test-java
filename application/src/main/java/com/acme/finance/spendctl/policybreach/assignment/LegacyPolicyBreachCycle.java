package com.acme.finance.spendctl.policybreach.assignment;

import com.acme.finance.kit.text.Text;

/** One legacy policy breach cycle, with what the planners need to act on it. */
public final class LegacyPolicyBreachCycle {
    private String code;
    private final String title;
    private int version;
    private final double margin;
    private final int limit;
    private int tenorDays;
    private String phone;
    private String reviewer;
    private final double approvalLimit;
    private final String entityCode;
    private final String region;
    private LegacyPolicyBreachCycleStatus status;

    public LegacyPolicyBreachCycle(
            String code,
            String title,
            int version,
            double margin,
            int limit,
            int tenorDays,
            String phone,
            String reviewer,
            double approvalLimit,
            String entityCode,
            String region,
            LegacyPolicyBreachCycleStatus status) {
        this.code = code;
        this.title = title;
        this.version = version;
        this.margin = margin;
        this.limit = limit;
        this.tenorDays = tenorDays;
        this.phone = phone;
        this.reviewer = reviewer;
        this.approvalLimit = approvalLimit;
        this.entityCode = entityCode;
        this.region = region;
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

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getMargin() {
        return margin;
    }

    public int getLimit() {
        return limit;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getRegion() {
        return region;
    }

    public LegacyPolicyBreachCycleStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyPolicyBreachCycleStatus status) {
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

    public boolean canMoveTo(LegacyPolicyBreachCycleStatus next) {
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
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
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

    public void moveTo(LegacyPolicyBreachCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy policy breach cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double adjustedExposure() {
        return Math.round((margin + (double) limit) * 100.0) / 100.0;
    }

    public LegacyPolicyBreachCycle copy() {
        return new LegacyPolicyBreachCycle(
                code,
                title,
                version,
                margin,
                limit,
                tenorDays,
                phone,
                reviewer,
                approvalLimit,
                entityCode,
                region,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
