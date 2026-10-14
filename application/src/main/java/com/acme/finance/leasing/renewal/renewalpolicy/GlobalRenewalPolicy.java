package com.acme.finance.leasing.renewal.renewalpolicy;

import com.acme.finance.kit.text.Text;

/** One global renewal policy, with what the planners need to act on it. */
public final class GlobalRenewalPolicy {
    private final String code;
    private final String name;
    private final int attempts;
    private final int sequence;
    private final double interestRate;
    private final double approvalLimit;
    private final double ratio;
    private final String channel;
    private GlobalRenewalPolicyStatus status;

    public GlobalRenewalPolicy(
            String code,
            String name,
            int attempts,
            int sequence,
            double interestRate,
            double approvalLimit,
            double ratio,
            String channel,
            GlobalRenewalPolicyStatus status) {
        this.code = code;
        this.name = name;
        this.attempts = attempts;
        this.sequence = sequence;
        this.interestRate = interestRate;
        this.approvalLimit = approvalLimit;
        this.ratio = ratio;
        this.channel = channel;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getSequence() {
        return sequence;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getRatio() {
        return ratio;
    }

    public String getChannel() {
        return channel;
    }

    public GlobalRenewalPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalRenewalPolicyStatus status) {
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

    public boolean canMoveTo(GlobalRenewalPolicyStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == GlobalRenewalPolicyStatus.PENDING || next == GlobalRenewalPolicyStatus.CLOSED;
            }
            case PENDING -> {
                return next == GlobalRenewalPolicyStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == GlobalRenewalPolicyStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                return next == GlobalRenewalPolicyStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(GlobalRenewalPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global renewal policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double adjustedVolume() {
        return Math.round((approvalLimit + interestRate) * 100.0) / 100.0;
    }

    public GlobalRenewalPolicy copy() {
        return new GlobalRenewalPolicy(
                code,
                name,
                attempts,
                sequence,
                interestRate,
                approvalLimit,
                ratio,
                channel,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
