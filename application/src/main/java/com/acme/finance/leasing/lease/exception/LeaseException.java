package com.acme.finance.leasing.lease.exception;

import com.acme.finance.kit.text.Text;

/** The record of a lease exception and its current status. */
public final class LeaseException {
    private String code;
    private String title;
    private int attempts;
    private final double minimum;
    private final double principal;
    private final double amount;
    private final String glAccount;
    private LeaseExceptionStatus status;

    public LeaseException(
            String code,
            String title,
            int attempts,
            double minimum,
            double principal,
            double amount,
            String glAccount,
            LeaseExceptionStatus status) {
        this.code = code;
        this.title = title;
        this.attempts = attempts;
        this.minimum = minimum;
        this.principal = principal;
        this.amount = amount;
        this.glAccount = glAccount;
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

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getAmount() {
        return amount;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public LeaseExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseExceptionStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LeaseExceptionStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == LeaseExceptionStatus.DONE || next == LeaseExceptionStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LeaseExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netVolume() {
        return Math.round(principal * minimum * 100.0) / 100.0;
    }

    public LeaseException copy() {
        return new LeaseException(code, title, attempts, minimum, principal, amount, glAccount, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
