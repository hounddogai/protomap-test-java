package com.acme.finance.spendctl.policybreach.breachwindow;

import com.acme.finance.kit.text.Text;

/** A manual policy breach rule as the policy breach team keeps it. */
public final class ManualPolicyBreachRule {
    private final String code;
    private final String title;
    private final double ratio;
    private final int batchSize;
    private final double amount;
    private final int graceDays;
    private final int sequence;
    private final double approvalLimit;
    private ManualPolicyBreachRuleStatus status;

    public ManualPolicyBreachRule(
            String code,
            String title,
            double ratio,
            int batchSize,
            double amount,
            int graceDays,
            int sequence,
            double approvalLimit,
            ManualPolicyBreachRuleStatus status) {
        this.code = code;
        this.title = title;
        this.ratio = ratio;
        this.batchSize = batchSize;
        this.amount = amount;
        this.graceDays = graceDays;
        this.sequence = sequence;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getRatio() {
        return ratio;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getAmount() {
        return amount;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getSequence() {
        return sequence;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public ManualPolicyBreachRuleStatus getStatus() {
        return status;
    }

    public void setStatus(ManualPolicyBreachRuleStatus status) {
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

    public boolean canMoveTo(ManualPolicyBreachRuleStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ManualPolicyBreachRuleStatus.READY;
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
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ManualPolicyBreachRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual policy breach rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netVolume() {
        return Math.round(((double) batchSize - (double) graceDays) * 100.0) / 100.0;
    }

    public ManualPolicyBreachRule copy() {
        return new ManualPolicyBreachRule(
                code,
                title,
                ratio,
                batchSize,
                amount,
                graceDays,
                sequence,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
