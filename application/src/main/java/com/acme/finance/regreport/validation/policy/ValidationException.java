package com.acme.finance.regreport.validation.policy;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A validation exception. Its code is unique within a tenant. */
public final class ValidationException {
    private String code;
    private String label;
    private final String reviewer;
    private final double maximum;
    private final boolean approved;
    private final double interestRate;
    private final List<String> tags;
    private final String fiscalPeriod;
    private final String currency;
    private ValidationExceptionStatus status;

    public ValidationException(
            String code,
            String label,
            String reviewer,
            double maximum,
            boolean approved,
            double interestRate,
            List<String> tags,
            String fiscalPeriod,
            String currency,
            ValidationExceptionStatus status) {
        this.code = code;
        this.label = label;
        this.reviewer = reviewer;
        this.maximum = maximum;
        this.approved = approved;
        this.interestRate = interestRate;
        this.tags = tags;
        this.fiscalPeriod = fiscalPeriod;
        this.currency = currency;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getMaximum() {
        return maximum;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getCurrency() {
        return currency;
    }

    public ValidationExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationExceptionStatus status) {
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

    public boolean canMoveTo(ValidationExceptionStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == ValidationExceptionStatus.REOPENED || next == ValidationExceptionStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ValidationExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "validation exception", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double projectedExposure() {
        return Math.round(interestRate * maximum * 100.0) / 100.0;
    }

    public ValidationException copy() {
        return new ValidationException(
                code,
                label,
                reviewer,
                maximum,
                approved,
                interestRate,
                tags,
                fiscalPeriod,
                currency,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
