package com.acme.finance.regreport.template.schedule;

import com.acme.finance.kit.text.Text;

/** A capped template metric as the template team keeps it. */
public final class CappedTemplateMetric {
    private final String code;
    private String name;
    private final double discount;
    private final String segment;
    private final double approvalLimit;
    private final double rate;
    private String glAccount;
    private CappedTemplateMetricStatus status;

    public CappedTemplateMetric(
            String code,
            String name,
            double discount,
            String segment,
            double approvalLimit,
            double rate,
            String glAccount,
            CappedTemplateMetricStatus status) {
        this.code = code;
        this.name = name;
        this.discount = discount;
        this.segment = segment;
        this.approvalLimit = approvalLimit;
        this.rate = rate;
        this.glAccount = glAccount;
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

    public double getDiscount() {
        return discount;
    }

    public String getSegment() {
        return segment;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getRate() {
        return rate;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public CappedTemplateMetricStatus getStatus() {
        return status;
    }

    public void setStatus(CappedTemplateMetricStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CappedTemplateMetricStatus next) {
        switch (status) {
            case OPEN -> {
                return next == CappedTemplateMetricStatus.RESOLVED || next == CappedTemplateMetricStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == CappedTemplateMetricStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == CappedTemplateMetricStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(CappedTemplateMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped template metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "capped template metric", code);
    }

    public double effectiveTotal() {
        return Math.round((approvalLimit - rate) * 100.0) / 100.0;
    }

    public CappedTemplateMetric copy() {
        return new CappedTemplateMetric(code, name, discount, segment, approvalLimit, rate, glAccount, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
