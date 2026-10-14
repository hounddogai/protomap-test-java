package com.acme.finance.revrec.contract.score;

import com.acme.finance.kit.text.Text;

/** The record of a fallback contract notice and its current status. */
public final class FallbackContractNotice {
    private String code;
    private final String label;
    private double approvalLimit;
    private int endsAt;
    private String region;
    private FallbackContractNoticeStatus status;

    public FallbackContractNotice(
            String code,
            String label,
            double approvalLimit,
            int endsAt,
            String region,
            FallbackContractNoticeStatus status) {
        this.code = code;
        this.label = label;
        this.approvalLimit = approvalLimit;
        this.endsAt = endsAt;
        this.region = region;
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

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public FallbackContractNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackContractNoticeStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FallbackContractNoticeStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == FallbackContractNoticeStatus.APPROVED;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == FallbackContractNoticeStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(FallbackContractNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback contract notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "fallback contract notice", code);
    }

    public double effectiveValue() {
        return Math.round(((double) endsAt + approvalLimit) * 100.0) / 100.0;
    }

    public FallbackContractNotice copy() {
        return new FallbackContractNotice(code, label, approvalLimit, endsAt, region, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
