package com.acme.finance.spendctl.spendlimit.estimate;

import com.acme.finance.kit.text.Text;

/** A spend limit quota. Its code is unique within a tenant. */
public final class SpendLimitQuota {
    private final String code;
    private String name;
    private final String checksum;
    private String reviewer;
    private final double maximum;
    private final double approvalLimit;
    private final String externalRef;
    private final String fiscalPeriod;
    private final String segment;
    private SpendLimitQuotaStatus status;

    public SpendLimitQuota(
            String code,
            String name,
            String checksum,
            String reviewer,
            double maximum,
            double approvalLimit,
            String externalRef,
            String fiscalPeriod,
            String segment,
            SpendLimitQuotaStatus status) {
        this.code = code;
        this.name = name;
        this.checksum = checksum;
        this.reviewer = reviewer;
        this.maximum = maximum;
        this.approvalLimit = approvalLimit;
        this.externalRef = externalRef;
        this.fiscalPeriod = fiscalPeriod;
        this.segment = segment;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getSegment() {
        return segment;
    }

    public SpendLimitQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitQuotaStatus status) {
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

    public boolean canMoveTo(SpendLimitQuotaStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(SpendLimitQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "spend limit quota", code);
    }

    public double adjustedLoad() {
        return Math.round((maximum - approvalLimit) * 100.0) / 100.0;
    }

    public SpendLimitQuota copy() {
        return new SpendLimitQuota(
                code,
                name,
                checksum,
                reviewer,
                maximum,
                approvalLimit,
                externalRef,
                fiscalPeriod,
                segment,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
