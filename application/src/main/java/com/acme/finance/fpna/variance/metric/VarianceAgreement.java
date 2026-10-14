package com.acme.finance.fpna.variance.metric;

import com.acme.finance.kit.text.Text;

/** A variance agreement as the variance team keeps it. */
public final class VarianceAgreement {
    private String code;
    private String name;
    private final int tenorDays;
    private final int durationMinutes;
    private final int retries;
    private final double weight;
    private final double maximum;
    private final String contactEmail;
    private String title;
    private final double approvalLimit;
    private final int priority;
    private VarianceAgreementStatus status;

    public VarianceAgreement(
            String code,
            String name,
            int tenorDays,
            int durationMinutes,
            int retries,
            double weight,
            double maximum,
            String contactEmail,
            String title,
            double approvalLimit,
            int priority,
            VarianceAgreementStatus status) {
        this.code = code;
        this.name = name;
        this.tenorDays = tenorDays;
        this.durationMinutes = durationMinutes;
        this.retries = retries;
        this.weight = weight;
        this.maximum = maximum;
        this.contactEmail = contactEmail;
        this.title = title;
        this.approvalLimit = approvalLimit;
        this.priority = priority;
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

    public void setName(String name) {
        this.name = name;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getRetries() {
        return retries;
    }

    public double getWeight() {
        return weight;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getPriority() {
        return priority;
    }

    public VarianceAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceAgreementStatus status) {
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

    public boolean canMoveTo(VarianceAgreementStatus next) {
        switch (status) {
            case OPEN -> {
                return next == VarianceAgreementStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == VarianceAgreementStatus.REOPENED || next == VarianceAgreementStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == VarianceAgreementStatus.REOPENED || next == VarianceAgreementStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == VarianceAgreementStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(VarianceAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "variance agreement", code);
    }

    public double weightedLoad() {
        return Math.round(((double) retries - approvalLimit) * 100.0) / 100.0;
    }

    public VarianceAgreement copy() {
        return new VarianceAgreement(
                code,
                name,
                tenorDays,
                durationMinutes,
                retries,
                weight,
                maximum,
                contactEmail,
                title,
                approvalLimit,
                priority,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
