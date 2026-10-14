package com.acme.finance.regreport.submission.exception;

import com.acme.finance.kit.text.Text;

/** One strict submission exception, with what the planners need to act on it. */
public final class StrictSubmissionException {
    private String code;
    private String label;
    private final String currency;
    private double budget;
    private String glAccount;
    private int startsAt;
    private final double minimum;
    private StrictSubmissionExceptionStatus status;

    public StrictSubmissionException(
            String code,
            String label,
            String currency,
            double budget,
            String glAccount,
            int startsAt,
            double minimum,
            StrictSubmissionExceptionStatus status) {
        this.code = code;
        this.label = label;
        this.currency = currency;
        this.budget = budget;
        this.glAccount = glAccount;
        this.startsAt = startsAt;
        this.minimum = minimum;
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

    public String getCurrency() {
        return currency;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getMinimum() {
        return minimum;
    }

    public StrictSubmissionExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(StrictSubmissionExceptionStatus status) {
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

    public boolean canMoveTo(StrictSubmissionExceptionStatus next) {
        switch (status) {
            case CREATED -> {
                return next == StrictSubmissionExceptionStatus.VALIDATED || next == StrictSubmissionExceptionStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == StrictSubmissionExceptionStatus.PUBLISHED || next == StrictSubmissionExceptionStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == StrictSubmissionExceptionStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(StrictSubmissionExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict submission exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedValue() {
        return Math.round(((double) startsAt - minimum) * 100.0) / 100.0;
    }

    public StrictSubmissionException copy() {
        return new StrictSubmissionException(code, label, currency, budget, glAccount, startsAt, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
