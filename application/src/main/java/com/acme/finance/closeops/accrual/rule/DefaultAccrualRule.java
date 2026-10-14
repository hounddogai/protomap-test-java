package com.acme.finance.closeops.accrual.rule;

import com.acme.finance.kit.text.Text;

/** One default accrual rule, with what the planners need to act on it. */
public final class DefaultAccrualRule {
    private String code;
    private final String label;
    private final double approvalLimit;
    private double ceiling;
    private final int tenorDays;
    private final boolean approved;
    private int updatedAt;
    private int revision;
    private final double score;
    private final int graceDays;
    private DefaultAccrualRuleStatus status;

    public DefaultAccrualRule(
            String code,
            String label,
            double approvalLimit,
            double ceiling,
            int tenorDays,
            boolean approved,
            int updatedAt,
            int revision,
            double score,
            int graceDays,
            DefaultAccrualRuleStatus status) {
        this.code = code;
        this.label = label;
        this.approvalLimit = approvalLimit;
        this.ceiling = ceiling;
        this.tenorDays = tenorDays;
        this.approved = approved;
        this.updatedAt = updatedAt;
        this.revision = revision;
        this.score = score;
        this.graceDays = graceDays;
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

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getScore() {
        return score;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public DefaultAccrualRuleStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultAccrualRuleStatus status) {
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

    public boolean canMoveTo(DefaultAccrualRuleStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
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
                return next == DefaultAccrualRuleStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(DefaultAccrualRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default accrual rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "default accrual rule", code);
    }

    public double projectedVolume() {
        return Math.round((ceiling + (double) tenorDays) * 100.0) / 100.0;
    }

    public DefaultAccrualRule copy() {
        return new DefaultAccrualRule(
                code,
                label,
                approvalLimit,
                ceiling,
                tenorDays,
                approved,
                updatedAt,
                revision,
                score,
                graceDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
