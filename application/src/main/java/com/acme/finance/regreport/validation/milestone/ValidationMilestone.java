package com.acme.finance.regreport.validation.milestone;

import com.acme.finance.kit.text.Text;

/** A validation milestone as the validation team keeps it. */
public final class ValidationMilestone {
    private String code;
    private String name;
    private final double minimum;
    private final double ratio;
    private final String externalRef;
    private final String phone;
    private int valueDate;
    private final String title;
    private double interestRate;
    private ValidationMilestoneStatus status;

    public ValidationMilestone(
            String code,
            String name,
            double minimum,
            double ratio,
            String externalRef,
            String phone,
            int valueDate,
            String title,
            double interestRate,
            ValidationMilestoneStatus status) {
        this.code = code;
        this.name = name;
        this.minimum = minimum;
        this.ratio = ratio;
        this.externalRef = externalRef;
        this.phone = phone;
        this.valueDate = valueDate;
        this.title = title;
        this.interestRate = interestRate;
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

    public double getMinimum() {
        return minimum;
    }

    public double getRatio() {
        return ratio;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getPhone() {
        return phone;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public String getTitle() {
        return title;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public ValidationMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationMilestoneStatus status) {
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

    public boolean canMoveTo(ValidationMilestoneStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ValidationMilestoneStatus.IN_REVIEW || next == ValidationMilestoneStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == ValidationMilestoneStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == ValidationMilestoneStatus.REOPENED || next == ValidationMilestoneStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ValidationMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "validation milestone", code);
    }

    public double adjustedLoad() {
        return Math.round((double) valueDate * minimum * 100.0) / 100.0;
    }

    public ValidationMilestone copy() {
        return new ValidationMilestone(
                code,
                name,
                minimum,
                ratio,
                externalRef,
                phone,
                valueDate,
                title,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
