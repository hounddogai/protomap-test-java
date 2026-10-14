package com.acme.finance.regreport.submission.adjustment;

import com.acme.finance.kit.text.Text;

/** A submission plan. Its code is unique within a tenant. */
public final class SubmissionPlan {
    private String code;
    private final String label;
    private final double interestRate;
    private int version;
    private final String locale;
    private double weight;
    private String name;
    private final boolean pinned;
    private SubmissionPlanStatus status;

    public SubmissionPlan(
            String code,
            String label,
            double interestRate,
            int version,
            String locale,
            double weight,
            String name,
            boolean pinned,
            SubmissionPlanStatus status) {
        this.code = code;
        this.label = label;
        this.interestRate = interestRate;
        this.version = version;
        this.locale = locale;
        this.weight = weight;
        this.name = name;
        this.pinned = pinned;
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

    public double getInterestRate() {
        return interestRate;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getLocale() {
        return locale;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isPinned() {
        return pinned;
    }

    public SubmissionPlanStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionPlanStatus status) {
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

    public boolean canMoveTo(SubmissionPlanStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == SubmissionPlanStatus.ACTIVE || next == SubmissionPlanStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == SubmissionPlanStatus.ACTIVE;
            }
            case ACTIVE -> {
                return next == SubmissionPlanStatus.SUSPENDED || next == SubmissionPlanStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SubmissionPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "submission plan", code);
    }

    public double adjustedLoad() {
        return Math.round(weight * (double) version * 100.0) / 100.0;
    }

    public SubmissionPlan copy() {
        return new SubmissionPlan(code, label, interestRate, version, locale, weight, name, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
