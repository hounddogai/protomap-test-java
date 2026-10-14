package com.acme.finance.spendctl.approvalchain.chainoverride;

import com.acme.finance.kit.text.Text;

/** A adaptive approval chain variance. Its code is unique within a tenant. */
public final class AdaptiveApprovalChainVariance {
    private final String code;
    private final String label;
    private final double approvalLimit;
    private final int tenorDays;
    private final String phone;
    private final double weight;
    private AdaptiveApprovalChainVarianceStatus status;

    public AdaptiveApprovalChainVariance(
            String code,
            String label,
            double approvalLimit,
            int tenorDays,
            String phone,
            double weight,
            AdaptiveApprovalChainVarianceStatus status) {
        this.code = code;
        this.label = label;
        this.approvalLimit = approvalLimit;
        this.tenorDays = tenorDays;
        this.phone = phone;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getPhone() {
        return phone;
    }

    public double getWeight() {
        return weight;
    }

    public AdaptiveApprovalChainVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveApprovalChainVarianceStatus status) {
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

    public boolean canMoveTo(AdaptiveApprovalChainVarianceStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == AdaptiveApprovalChainVarianceStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == AdaptiveApprovalChainVarianceStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveApprovalChainVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive approval chain variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedLoad() {
        return Math.round(approvalLimit * (double) tenorDays * 100.0) / 100.0;
    }

    public AdaptiveApprovalChainVariance copy() {
        return new AdaptiveApprovalChainVariance(code, label, approvalLimit, tenorDays, phone, weight, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
