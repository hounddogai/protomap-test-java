package com.acme.finance.spendctl.policybreach.metric;

import com.acme.finance.kit.text.Text;

/** A rolling policy breach metric. Its code is unique within a tenant. */
public final class RollingPolicyBreachMetric {
    private String code;
    private String title;
    private String glAccount;
    private final int tenorDays;
    private final double approvalLimit;
    private RollingPolicyBreachMetricStatus status;

    public RollingPolicyBreachMetric(
            String code,
            String title,
            String glAccount,
            int tenorDays,
            double approvalLimit,
            RollingPolicyBreachMetricStatus status) {
        this.code = code;
        this.title = title;
        this.glAccount = glAccount;
        this.tenorDays = tenorDays;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public RollingPolicyBreachMetricStatus getStatus() {
        return status;
    }

    public void setStatus(RollingPolicyBreachMetricStatus status) {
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

    public boolean canMoveTo(RollingPolicyBreachMetricStatus next) {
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
                return next == RollingPolicyBreachMetricStatus.PUBLISHED;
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

    public void moveTo(RollingPolicyBreachMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling policy breach metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "rolling policy breach metric", code);
    }

    public double weightedExposure() {
        return Math.round((approvalLimit + (double) tenorDays) * 100.0) / 100.0;
    }

    public RollingPolicyBreachMetric copy() {
        return new RollingPolicyBreachMetric(code, title, glAccount, tenorDays, approvalLimit, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
