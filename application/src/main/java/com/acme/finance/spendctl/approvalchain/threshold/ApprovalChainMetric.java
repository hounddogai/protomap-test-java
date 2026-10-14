package com.acme.finance.spendctl.approvalchain.threshold;

import com.acme.finance.kit.text.Text;

/** One approval chain metric, with what the planners need to act on it. */
public final class ApprovalChainMetric {
    private String code;
    private final String title;
    private double weight;
    private final double interestRate;
    private String summary;
    private String phone;
    private ApprovalChainMetricStatus status;

    public ApprovalChainMetric(
            String code,
            String title,
            double weight,
            double interestRate,
            String summary,
            String phone,
            ApprovalChainMetricStatus status) {
        this.code = code;
        this.title = title;
        this.weight = weight;
        this.interestRate = interestRate;
        this.summary = summary;
        this.phone = phone;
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

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public ApprovalChainMetricStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainMetricStatus status) {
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

    public boolean canMoveTo(ApprovalChainMetricStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ApprovalChainMetricStatus.REJECTED || next == ApprovalChainMetricStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == ApprovalChainMetricStatus.REJECTED;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ApprovalChainMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netExposure() {
        return Math.round(weight * interestRate * 100.0) / 100.0;
    }

    public ApprovalChainMetric copy() {
        return new ApprovalChainMetric(code, title, weight, interestRate, summary, phone, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
