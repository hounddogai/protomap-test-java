package com.acme.finance.credit.limitbreach.request;

import com.acme.finance.kit.text.Text;

/** One limit breach rule, with what the planners need to act on it. */
public final class LimitBreachRule {
    private String code;
    private final String title;
    private String checksum;
    private double threshold;
    private final int priority;
    private final double ratio;
    private final int retries;
    private final String costCenter;
    private final String channel;
    private final double approvalLimit;
    private LimitBreachRuleStatus status;

    public LimitBreachRule(
            String code,
            String title,
            String checksum,
            double threshold,
            int priority,
            double ratio,
            int retries,
            String costCenter,
            String channel,
            double approvalLimit,
            LimitBreachRuleStatus status) {
        this.code = code;
        this.title = title;
        this.checksum = checksum;
        this.threshold = threshold;
        this.priority = priority;
        this.ratio = ratio;
        this.retries = retries;
        this.costCenter = costCenter;
        this.channel = channel;
        this.approvalLimit = approvalLimit;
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

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public int getPriority() {
        return priority;
    }

    public double getRatio() {
        return ratio;
    }

    public int getRetries() {
        return retries;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getChannel() {
        return channel;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public LimitBreachRuleStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachRuleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LimitBreachRuleStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == LimitBreachRuleStatus.GRANTED || next == LimitBreachRuleStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == LimitBreachRuleStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(LimitBreachRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double adjustedVolume() {
        return Math.round((threshold - approvalLimit) * 100.0) / 100.0;
    }

    public LimitBreachRule copy() {
        return new LimitBreachRule(
                code,
                title,
                checksum,
                threshold,
                priority,
                ratio,
                retries,
                costCenter,
                channel,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
