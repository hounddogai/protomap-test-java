package com.acme.finance.credit.covenant.covenantclaim;

import com.acme.finance.kit.text.Text;

/** One covenant exception, with what the planners need to act on it. */
public final class CovenantException {
    private final String code;
    private String title;
    private final double interestRate;
    private int tenorDays;
    private String currency;
    private final double weight;
    private final double approvalLimit;
    private CovenantExceptionStatus status;

    public CovenantException(
            String code,
            String title,
            double interestRate,
            int tenorDays,
            String currency,
            double weight,
            double approvalLimit,
            CovenantExceptionStatus status) {
        this.code = code;
        this.title = title;
        this.interestRate = interestRate;
        this.tenorDays = tenorDays;
        this.currency = currency;
        this.weight = weight;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public double getWeight() {
        return weight;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public CovenantExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantExceptionStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CovenantExceptionStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == CovenantExceptionStatus.REVOKED || next == CovenantExceptionStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CovenantExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "covenant exception", code);
    }

    public double adjustedExposure() {
        return Math.round((double) tenorDays * interestRate * 100.0) / 100.0;
    }

    public CovenantException copy() {
        return new CovenantException(code, title, interestRate, tenorDays, currency, weight, approvalLimit, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
