package com.acme.finance.spendctl.approvalchain.chainassignment;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a approval chain policy and its current status. */
public final class ApprovalChainPolicy {
    private String code;
    private final String name;
    private final double taxRate;
    private final List<String> tags;
    private double fxRate;
    private final double threshold;
    private String summary;
    private final String channel;
    private final String externalRef;
    private final double discount;
    private final double approvalLimit;
    private ApprovalChainPolicyStatus status;

    public ApprovalChainPolicy(
            String code,
            String name,
            double taxRate,
            List<String> tags,
            double fxRate,
            double threshold,
            String summary,
            String channel,
            String externalRef,
            double discount,
            double approvalLimit,
            ApprovalChainPolicyStatus status) {
        this.code = code;
        this.name = name;
        this.taxRate = taxRate;
        this.tags = tags;
        this.fxRate = fxRate;
        this.threshold = threshold;
        this.summary = summary;
        this.channel = channel;
        this.externalRef = externalRef;
        this.discount = discount;
        this.approvalLimit = approvalLimit;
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

    public double getTaxRate() {
        return taxRate;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getChannel() {
        return channel;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getDiscount() {
        return discount;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public ApprovalChainPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainPolicyStatus status) {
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

    public boolean canMoveTo(ApprovalChainPolicyStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ApprovalChainPolicyStatus.SCHEDULED || next == ApprovalChainPolicyStatus.COMPLETED;
            }
            case SCHEDULED -> {
                return next == ApprovalChainPolicyStatus.IN_PROGRESS || next == ApprovalChainPolicyStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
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

    public void moveTo(ApprovalChainPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double projectedLoad() {
        return Math.round(threshold * discount * 100.0) / 100.0;
    }

    public ApprovalChainPolicy copy() {
        return new ApprovalChainPolicy(
                code,
                name,
                taxRate,
                tags,
                fxRate,
                threshold,
                summary,
                channel,
                externalRef,
                discount,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
