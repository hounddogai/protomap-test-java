package com.acme.finance.investor.fund.preference;

import com.acme.finance.kit.text.Text;

/** One fund request, with what the planners need to act on it. */
public final class FundRequest {
    private String code;
    private String title;
    private final String currency;
    private final double ceiling;
    private final boolean active;
    private FundRequestStatus status;

    public FundRequest(
            String code,
            String title,
            String currency,
            double ceiling,
            boolean active,
            FundRequestStatus status) {
        this.code = code;
        this.title = title;
        this.currency = currency;
        this.ceiling = ceiling;
        this.active = active;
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

    public String getCurrency() {
        return currency;
    }

    public double getCeiling() {
        return ceiling;
    }

    public boolean isActive() {
        return active;
    }

    public FundRequestStatus getStatus() {
        return status;
    }

    public void setStatus(FundRequestStatus status) {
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

    public boolean canMoveTo(FundRequestStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == FundRequestStatus.PENDING || next == FundRequestStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == FundRequestStatus.SUSPENDED || next == FundRequestStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == FundRequestStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(FundRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "fund request", code);
    }

    public double measuredValue() {
        return ceiling;
    }

    public FundRequest copy() {
        return new FundRequest(code, title, currency, ceiling, active, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
